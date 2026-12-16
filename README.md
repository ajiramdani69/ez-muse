# Muse Multi Web

Prototype Android app with five isolated WebView profiles.

## Important
- This is a WebView wrapper, not a modified or cloned Muse APK.
- Enter the official Muse website URL that you normally use in Chrome.
- Each profile activity runs in a separate Android process and uses a distinct WebView data directory suffix. This separates cookies and web storage between the five profiles.
- Google sign-in providers may block embedded WebViews. If sign-in is blocked, use a sign-in method officially supported by the service; do not try to bypass its security controls.
- A VPN only changes network routing/IP as provided by the VPN service. It does not change account country, device identity, or service eligibility.
- Do not use this app to evade regional restrictions or terms of service.

## Build
Open this repository in GitHub and run the `Build Muse Multi Web APK` workflow under Actions. Download the `Muse-Multi-Web-debug` artifact.
