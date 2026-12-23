# Application Android Recharge-Express

Projet mobile séparé du site web existant. Capacitor affiche Recharge-Express dans une WebView intégrée à l'application : le client n'a pas besoin d'ouvrir Chrome et ne voit pas sa barre d'adresse.

## Identifiants
- Nom affiché : `Recharge-Express`
- Identifiant Android conservé pour les mises à jour : `com.betrecharge.app`
- Ressources web embarquées : `www/`
- Origine web configurée : `https://bet-recharge-git-main-betrechargeadmin-4227.vercel.app`

## Pourquoi l'application conserve l'origine web HTTPS
Le site utilise Supabase et Cloudflare Turnstile. Pour éviter de casser les contrôles d'origine, l'APK charge actuellement le site HTTPS dans sa WebView. Les fichiers `index.html`, `manifest.json`, `app-icon.svg` et `sw.js` sont aussi copiés dans `www/` comme ressources du projet, mais le paramètre `server.url` fait que la version de test dépend d'une connexion Internet et charge le site publié. Ne pas retirer ce paramètre avant d'avoir testé les autorisations CORS Supabase et le domaine Turnstile avec une origine locale Capacitor.

## État de préparation
- [x] Projet mobile séparé dans `android-app/`.
- [x] Dépendances Capacitor déclarées.
- [x] Identifiant Android `com.betrecharge.app` conservé.
- [x] Nom Android défini sur `Recharge-Express`.
- [x] Configuration Capacitor et origine HTTPS.
- [x] Ressource du logo RE préparée pour l'icône Android.
- [x] Écran de démarrage Android configuré avec le fond bleu `#245A83` en mode clair et sombre; le logo existant est conservé.
- [ ] Générer et compiler le projet Android natif.
- [ ] Installer et tester un APK debug sur un téléphone Android.
- [ ] Tester connexion, dépôt et demande de retrait sans effectuer de transaction réelle.
- [ ] Créer une clé de signature de publication, la conserver hors du dépôt, puis générer l'APK release signé.
- [ ] Vérifier les mises à jour signées avec la même clé avant distribution aux clients.

## Préparer le projet
Depuis ce dossier, avec Node.js et Android Studio / Android SDK installés :

```bash
npm install
npx cap add android
npx cap sync android
npx cap open android
```

Après chaque mise à jour des ressources web :

```bash
npx cap sync android
```

## Sécurité
- Ne jamais mettre de secrets Supabase, clés privées ou identifiants de signature dans Git ou dans l'APK.
- Ne pas effectuer de paiement réel pour tester l'APK.
- Ne pas désactiver Turnstile ni les contrôles de sécurité.
- La clé de signature de publication doit rester privée et être sauvegardée en lieu sûr.
- Les mises à jour Android doivent être signées avec la même clé que la première version.

**Important :** le nom affiché est configuré. L'APK doit encore être recompilé et installé pour que le téléphone affiche le nouveau nom.
