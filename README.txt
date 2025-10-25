TimeLoggerApp_v2 - Android Studio project (Kotlin + Room + Edit/Delete with Picker Dialogs)

Features:
- Record current time (Main screen)
- View records (RecyclerView)
- Edit a record via DatePicker + TimePicker dialogs (Material dark theme)
- Delete a record with confirmation dialog
- Data stored persistently using Room

How to build APK:
1. Copy the TimeLoggerApp_v2 folder to your computer.
2. Open Android Studio -> Open an existing project -> choose the TimeLoggerApp_v2 folder.
3. Let Android Studio sync and download Gradle / dependencies (internet required).
4. Build -> Build Bundle(s) / APK(s) -> Build APK(s).
5. After successful build, you'll find the APK in: app/build/outputs/apk/debug/app-debug.apk

Notes:
- If you want a signed release APK, generate a keystore and use Build -> Generate Signed Bundle / APK.
- Tell me if you want CSV export, filtering by date range, or auto-backup features.
