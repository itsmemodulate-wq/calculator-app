# Calculator

A simple mobile calculator that runs in the browser — and doubles as an Android app.

## Secret code

Type **2026** and press **=** — it opens Spotify.

## Install on Android

### Easiest: install the web app (PWA)

1. Turn on GitHub Pages for this repo (Settings → Pages → Deploy from branch → `main` / root).
2. Open the Pages link in Chrome on your phone.
3. Tap the ⋮ menu → **Install app** (or "Add to Home screen").
4. The calculator now lives on your home screen like a normal app, and works offline.

### Real APK: build the native Android project

The `android/` folder is a complete Android Studio project (Kotlin WebView wrapper). Open it in Android Studio and build an APK — see [android/README.md](android/README.md).

## Features

- Add, subtract, multiply, divide, percent, backspace, and clear
- Large touch-friendly buttons sized for phones
- Installable on Android (PWA) or buildable as a native APK
- Works offline once installed
