# Matte Minimal — Lawnchair icon pack source

This is an Android Studio project that packages the 110 PNG assets as a standard ADW-compatible icon pack. It includes:
- `res/xml/appfilter.xml` for automatic mappings to common app launcher activities
- `res/xml/drawable.xml` for manual icon selection
- all 110 individual PNGs in `drawable-nodpi`
- ADW/Nova icon-pack discovery intent filters

## Build the APK
1. Install Android Studio (with Android SDK Platform 35) and JDK 17.
2. Open this folder in Android Studio and allow Gradle sync.
3. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Find the debug APK at `app/build/outputs/apk/debug/app-debug.apk`.
5. Transfer the APK to your Android phone and install it. If prompted, allow installs from that file manager.
6. In Lawnchair: **Home settings > General > Icon packs > Matte Minimal**.

For a release APK, use **Build > Generate Signed Bundle / APK** and create a signing key.

## Notes
- This project is an installable icon-pack app source project, not a precompiled APK.
- App activity class names vary by app version/device. The `drawable.xml` picker makes all included artwork manually selectable even if an automatic mapping does not match your installed app.
- Some generated marks are approximate interpretations rather than official brand assets.
