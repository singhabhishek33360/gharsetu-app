# GharSetu

Verified rooms, PGs and family flats in Bhagalpur, Muzaffarpur and Darbhanga.

- `docs/` holds the web app (served by GitHub Pages when Pages is on).
- `app/` is the Android app. It bundles the same files from `docs/` and shows them in a WebView, so it works offline.
- Every push to `main` builds a debug APK in GitHub Actions (Actions tab, "GharSetu-debug-apk" artifact).
