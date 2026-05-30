# AccessControl – Android Permission Verification App

> An Android application demonstrating **runtime permission handling** for Camera and Storage access, built with Java and Material Design components.

---

## 📱 Overview

**AccessControl** is a clean, educational Android app that showcases how to correctly request, verify, and handle runtime permissions introduced in Android 6.0 (API 23+). It handles both legacy and modern Android permission APIs, including the `READ_MEDIA_IMAGES` permission added in Android 13 (API 33 / Tiramisu).

---

## ✨ Features

| Feature | Description |
|---|---|
| 📷 Request Camera Permission | Prompts the user to grant `CAMERA` permission at runtime |
| 🎥 Open Camera | Launches the camera app if permission is granted |
| 🗂️ Request Storage Permission | Handles `READ_EXTERNAL_STORAGE` (API < 33) and `READ_MEDIA_IMAGES` (API 33+) |
| 🖼️ Open Gallery | Opens the image gallery if storage permission is granted |
| ⚙️ Reset Permissions | Navigates directly to the App Settings page for manual permission management |
| 📊 Status Display | Real-time status TextView showing the result of every permission action |

---

## 🏗️ Project Structure

```
permissions25/
├── app/
│   ├── build.gradle                   # App-level build config (minSdk 24, targetSdk 34)
│   └── src/main/
│       ├── AndroidManifest.xml        # Declared permissions: CAMERA, READ_EXTERNAL_STORAGE, READ_MEDIA_IMAGES
│       ├── java/com/example/permissions25/
│       │   └── MainActivity.java      # Core permission logic and UI event handling
│       └── res/
│           ├── layout/
│           │   └── activity_main.xml  # LinearLayout with 5 buttons + status TextView
│           └── values/
│               ├── strings.xml        # App name and string resources
│               └── themes.xml         # Material Components DayNight theme
├── build.gradle                       # Root-level build config
├── settings.gradle                    # Module settings
├── gradle.properties                  # Gradle JVM and build properties
└── gradle/wrapper/
    └── gradle-wrapper.properties      # Gradle version pinning
```

---

## 🔑 Permissions Handled

```xml
<!-- Camera -->
<uses-permission android:name="android.permission.CAMERA" />

<!-- Storage (Legacy – Android 6 to 12) -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />

<!-- Storage (Modern – Android 13+) -->
<uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />
```

The app automatically selects the correct storage permission based on the running Android version using `Build.VERSION.SDK_INT`.

---

## 🧠 Architecture & Logic

- **Single Activity** architecture (`MainActivity.java`)
- **Permission check** via `ContextCompat.checkSelfPermission()`
- **Permission request** via `ActivityCompat.requestPermissions()`
- **Callback handling** via `onRequestPermissionsResult()`
- **Intent-based** camera and gallery launch using `MediaStore` actions
- **Settings navigation** via `Settings.ACTION_APPLICATION_DETAILS_SETTINGS`

---

## 🛠️ Tech Stack

| Component | Version |
|---|---|
| Language | Java |
| Min SDK | 24 (Android 7.0 Nougat) |
| Target SDK | 34 (Android 14) |
| AppCompat | 1.6.1 |
| Material Components | 1.9.0 |
| Build Tool | Gradle with Wrapper |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (Arctic Fox or later)
- Android device or emulator running API 24+

### Steps
1. **Clone the repository**
   ```bash
   git clone https://github.com/saicharan-balina/AccessControl-Android-Permission-Verification-App.git
   ```
2. **Open in Android Studio**
   - File → Open → select the `permissions25/` folder
3. **Sync Gradle**
   - Let Android Studio sync dependencies automatically
4. **Run the app**
   - Connect a device or start an emulator
   - Click ▶ Run

---

## 📸 How It Works

1. Tap **"Request Camera Permission"** → system dialog appears → grant or deny
2. Tap **"Open Camera"** → camera launches if granted, otherwise status shows denied
3. Tap **"Request Storage Permission"** → prompts appropriate permission based on Android version
4. Tap **"Open Storage / Gallery"** → image picker opens if granted
5. Tap **"Reset Permissions"** → navigates to App Settings for manual control
6. The **status bar** at the bottom updates after every action

---

## 📄 License

This project is for educational purposes. Feel free to use and modify it.
