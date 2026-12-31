# Flashing Studio for Android

The preview APK runs the packaged web editor locally on Android 8 or newer with a current Android System WebView. It imports through the system picker or camera app and saves PDF or JSON through the system document picker. It does not request network or broad storage access. Convert HEIC photos to JPEG first if the device cannot decode them locally.

## Build

Use JDK 17, Android SDK Platform 35 and Gradle 8.11.1. Keep the android folder beside the released index.html and icon-512.png. Open this folder in Android Studio or run `gradle :app:assembleDebug` here. The preview file is at `app/build/outputs/apk/debug/app-debug.apk`. The GitHub Actions workflow checks the package, signature and assets and exports the APK as a build artifact.

## Test and update

Test imports, both sheet layouts, direct edits, saving a PDF and reopening a JSON project with the phone offline. Save a JSON copy before uninstalling. The browser, preview app and any future store release have separate local drafts. A fresh CI preview can use a different test signing key and require uninstalling an earlier preview. Production distribution needs a stable private release key and a new version code. Never commit a key to this repository.

