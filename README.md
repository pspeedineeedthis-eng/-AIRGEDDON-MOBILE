# AIRGEDDON MOBILE

Android 16-compatible safe Wi-Fi connection diagnostics companion inspired by the uploaded Airgeddon project.

## Build APK
1. Open the **Actions** tab in GitHub.
2. Select **Build Android APK**.
3. Press **Run workflow**.
4. When it finishes, open the run and download the **AIRGEDDON_MOBILE** artifact.
5. Extract the ZIP to obtain `app-debug.apk`.

This app reports the current connection and, where Android permits, details of the currently connected Wi-Fi network. It does not scan nearby networks. Android restricts nearby Wi-Fi scans to platform APIs and permissions not included in this minimal build.

No credentials are collected. No packet injection, deauthentication, handshake capture, or password cracking.
