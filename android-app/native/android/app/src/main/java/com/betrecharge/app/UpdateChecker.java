package com.betrecharge.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.webkit.URLUtil;
import androidx.core.content.FileProvider;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class UpdateChecker {
    private static final String MANIFEST_URL = "https://github.com/Bet-Recharge/-Bet-Recharge/releases/latest/download/latest.json";
    private static final String APK_NAME = "recharge-express-update.apk";
    private static final String PREFS = "recharge_express_updates";
    private static final String KEY_DISMISSED = "dismissed_version";
    private static final String KEY_PENDING_URL = "pending_url";
    private static final String KEY_DOWNLOAD_ID = "download_id";
    private static final String KEY_INSTALL_READY = "install_ready";

    private final Activity activity;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final SharedPreferences prefs;
    private long downloadId = -1;

    public UpdateChecker(Activity activity) {
        this.activity = activity;
        this.prefs = activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public void checkForUpdate() {
        executor.execute(() -> {
            HttpURLConnection connection = null;
            try {
                connection = (HttpURLConnection) new URL(MANIFEST_URL).openConnection();
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(10000);
                connection.setRequestMethod("GET");
                connection.setRequestProperty("Cache-Control", "no-cache");
                if (connection.getResponseCode() != 200) return;
                StringBuilder body = new StringBuilder();
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) body.append(line);
                }
                JSONObject manifest = new JSONObject(body.toString());
                long latestCode = manifest.getLong("versionCode");
                String latestName = manifest.optString("versionName", "nouvelle version");
                String apkUrl = manifest.getString("apkUrl");
                String notes = manifest.optString("notes", "Améliorations et corrections.");
                long installedCode = installedVersionCode();
                if (latestCode <= installedCode || latestCode <= prefs.getLong(KEY_DISMISSED, 0)) return;
                main.post(() -> showUpdateDialog(latestCode, latestName, apkUrl, notes));
            } catch (Exception ignored) {
                // Aucune connexion ou manifeste indisponible : l'application continue normalement.
            } finally {
                if (connection != null) connection.disconnect();
            }
        });
    }

    private long installedVersionCode() throws Exception {
        PackageInfo info = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0);
        return Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
    }

    private void showUpdateDialog(long code, String name, String apkUrl, String notes) {
        if (activity.isFinishing() || activity.isDestroyed()) return;
        new AlertDialog.Builder(activity)
                .setTitle("Mise à jour disponible")
                .setMessage("Recharge-Express " + name + " est disponible.\n\n" + notes + "\n\nTélécharger la mise à jour ?")
                .setPositiveButton("Télécharger", (dialog, which) -> {
                    prefs.edit().putLong(KEY_DISMISSED, 0).putString(KEY_PENDING_URL, apkUrl).apply();
                    continueUpdate();
                })
                .setNegativeButton("Plus tard", (dialog, which) -> prefs.edit().putLong(KEY_DISMISSED, code).apply())
                .setCancelable(true)
                .show();
    }

    public void onResume() {
        String pending = prefs.getString(KEY_PENDING_URL, null);
        if (pending != null && Build.VERSION.SDK_INT >= 26 && activity.getPackageManager().canRequestPackageInstalls()) {
            startDownload(pending);
        }
    }

    private void continueUpdate() {
        if (Build.VERSION.SDK_INT >= 26 && !activity.getPackageManager().canRequestPackageInstalls()) {
            new AlertDialog.Builder(activity)
                    .setTitle("Autoriser l'installation")
                    .setMessage("Android doit autoriser Recharge-Express à installer les mises à jour téléchargées.")
                    .setPositiveButton("Continuer", (d, w) -> {
                        Intent intent = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                                Uri.parse("package:" + activity.getPackageName()));
                        activity.startActivity(intent);
                    })
                    .setNegativeButton("Annuler", (d, w) -> prefs.edit().remove(KEY_PENDING_URL).apply())
                    .show();
            return;
        }
        String url = prefs.getString(KEY_PENDING_URL, null);
        if (url != null) startDownload(url);
    }

    private void startDownload(String url) {
        if (url == null || !URLUtil.isHttpsUrl(url)) return;
        if (downloadId != -1) return;
        try {
            File target = new File(activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
            if (target.exists()) target.delete();
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
            request.setTitle("Mise à jour Recharge-Express");
            request.setDescription("Téléchargement de la nouvelle version…");
            request.setMimeType("application/vnd.android.package-archive");
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
            request.setDestinationInExternalFilesDir(activity, Environment.DIRECTORY_DOWNLOADS, APK_NAME);
            DownloadManager manager = (DownloadManager) activity.getSystemService(Context.DOWNLOAD_SERVICE);
            downloadId = manager.enqueue(request);
            prefs.edit().putLong(KEY_DOWNLOAD_ID, downloadId).putBoolean(KEY_INSTALL_READY, false).apply();
        } catch (Exception ignored) {
            downloadId = -1;
        }
    }

    public void onDownloadComplete(long completedId) {
        long expected = prefs.getLong(KEY_DOWNLOAD_ID, -1);
        if (completedId != expected || expected < 0) return;
        downloadId = -1;
        DownloadManager manager = (DownloadManager) activity.getSystemService(Context.DOWNLOAD_SERVICE);
        DownloadManager.Query query = new DownloadManager.Query().setFilterById(completedId);
        try (android.database.Cursor cursor = manager.query(query)) {
            if (cursor == null || !cursor.moveToFirst()) return;
            int status = cursor.getInt(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_STATUS));
            if (status != DownloadManager.STATUS_SUCCESSFUL) {
                main.post(() -> new AlertDialog.Builder(activity)
                        .setTitle("Téléchargement échoué")
                        .setMessage("La mise à jour n'a pas pu être téléchargée. Réessayez plus tard.")
                        .setPositiveButton("OK", null).show());
                prefs.edit().remove(KEY_PENDING_URL).remove(KEY_DOWNLOAD_ID).putBoolean(KEY_INSTALL_READY, false).apply();
                return;
            }
        } catch (Exception ignored) { return; }
        prefs.edit().remove(KEY_PENDING_URL).remove(KEY_DOWNLOAD_ID).putBoolean(KEY_INSTALL_READY, true).apply();
        main.post(this::installDownloadedApk);
    }

    private void installDownloadedApk() {
        try {
            File apk = new File(activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
            if (!apk.isFile() || apk.length() == 0) return;
            if (Build.VERSION.SDK_INT >= 26 && !activity.getPackageManager().canRequestPackageInstalls()) {
                prefs.edit().putString(KEY_PENDING_URL, "downloaded").apply();
                continueUpdate();
                return;
            }
            Uri uri = FileProvider.getUriForFile(activity, activity.getPackageName() + ".fileprovider", apk);
            Intent install = new Intent(Intent.ACTION_VIEW);
            install.setDataAndType(uri, "application/vnd.android.package-archive");
            install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            install.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            prefs.edit().putBoolean(KEY_INSTALL_READY, false).apply();
            activity.startActivity(install);
        } catch (Exception ignored) {
            prefs.edit().putBoolean(KEY_INSTALL_READY, true).apply();
            new AlertDialog.Builder(activity).setTitle("Installation impossible")
                    .setMessage("Ouvrez le fichier téléchargé et relancez l'installation.")
                    .setPositiveButton("OK", null).show();
        }
    }

    public void resumeInstallIfReady() {
        File apk = new File(activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
        if (apk.isFile() && apk.length() > 0 && prefs.getBoolean(KEY_INSTALL_READY, false)) {
            if (Build.VERSION.SDK_INT >= 26 && !activity.getPackageManager().canRequestPackageInstalls()) {
                continueUpdate();
            } else {
                installDownloadedApk();
            }
            return;
        }
        String pending = prefs.getString(KEY_PENDING_URL, null);
        if (pending != null && !"downloaded".equals(pending)) onResume();
    }
}
