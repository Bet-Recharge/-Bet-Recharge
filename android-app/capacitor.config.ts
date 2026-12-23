import type { CapacitorConfig } from "@capacitor/cli";

const config: CapacitorConfig = {
  appId: "com.betrecharge.app",
  appName: "Recharge-Express",
  webDir: "www",
  // Conserve l'origine HTTPS officielle pendant les tests natifs :
  // Supabase et Cloudflare Turnstile dépendent de l'origine web autorisée.
  // L'interface s'ouvre dans la WebView de l'APK, pas dans Chrome.
  server: {
    url: "https://bet-recharge-git-main-betrechargeadmin-4227.vercel.app",
    cleartext: false
  },
  android: {
    allowMixedContent: false
  }
};

export default config;
