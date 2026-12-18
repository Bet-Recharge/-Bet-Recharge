import type { CapacitorConfig } from "@capacitor/cli";

const config: CapacitorConfig = {
  appId: "com.betrecharge.app",
  appName: "BET-RECHARGE",
  webDir: "www",
  android: {
    allowMixedContent: false
  }
};

export default config;
