# Calculator — Android app

A native Android wrapper (WebView) around the same mobile calculator web app.

## Build an APK

1. Install [Android Studio](https://developer.android.com/studio).
2. Open the `android/` folder in this repo as a project.
3. Let Gradle sync finish, then **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
4. Install the APK on your phone (you may need to allow installs from unknown sources).

## How it works

- The calculator UI (`index.html`) is bundled in `app/src/main/assets/www/` and loaded in a full-screen WebView.
- Typing **2026** and pressing **=** navigates to Spotify. The WebView intercepts that and launches the Spotify app via an Android intent (falling back to the website if the app isn't installed).

## Note

The web version at the repo root is also installable directly on Android Chrome as a PWA (open the GitHub Pages link → "Install app"). This `android/` project is for building a real APK.
