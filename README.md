# PhoneLocker

A safe Android visual lock-screen demo for Samsung Galaxy A55 and other Android devices.

## What it does
- Brief, low-intensity screen flicker on launch.
- Minimal black screen with the text **ТЕЛЕФОН ЗАБЛОКИРОВАН**.
- Password field accepts the universal demo code: `247096`.
- Correct code closes the demo app.
- No Root and no internet required at runtime.

## Important limitation
This is a normal Android application, **not a device-wide locker**. It does not prevent leaving the app, block Android Settings, disable system navigation, interfere with emergency functions, or use Device Owner / Accessibility to seize control of the phone. Android's normal navigation and recovery remain available.

The universal code is intentionally not secret and must not be used to protect personal data.

## Build
Open this repository in Android Studio, allow Gradle sync, then choose **Build → Build APK(s)**. The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Demo code
`247096`
