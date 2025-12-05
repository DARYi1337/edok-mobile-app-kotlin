# Nutrition Helper

A simple Android application for tracking nutrition, calculating calories, and ordering food.

## Features

- Simple authentication
- Daily nutrition tracker
- Calorie calculator
- Food order aggregator
- Camera feature for food scanning and analysis
- Settings screen

## Project Structure

```
app/
├── src/
│   └── main/
│       ├── java/com/nutritionhelper/
│       │   ├── ui/
│       │   │   ├── auth/          # Authentication
│       │   │   ├── main/          # Main activity with navigation
│       │   │   ├── camera/        # Camera functionality
│       │   │   ├── tracker/       # Daily tracker
│       │   │   ├── calculator/    # Calorie calculator
│       │   │   ├── aggregator/    # Food order aggregator
│       │   │   └── settings/      # Settings screen
│       │   └── MainApplication.kt
│       ├── res/                   # Resources (layouts, strings, etc.)
│       └── AndroidManifest.xml
└── build.gradle.kts
```

## Setup Instructions for Windows

### Prerequisites

1. **Install Android Studio**
   - Download from: https://developer.android.com/studio
   - Run the installer and follow the setup wizard
   - Make sure to install:
     - Android SDK
     - Android SDK Platform
     - Android Virtual Device (AVD)
     - Kotlin plugin (usually included by default)

2. **System Requirements**
   - Windows 10/11 (64-bit)
   - At least 8GB RAM (16GB recommended)
   - 8GB free disk space for Android Studio and SDK

### Opening the Project

1. **Launch Android Studio**
   - Open Android Studio from Start Menu
   - Wait for it to fully load

2. **Open the Project**
   - Click "Open" on the welcome screen (or File → Open)
   - Navigate to: `D:\Kotlin Edok`
   - Select the folder and click "OK"

3. **First Time Setup**
   - Android Studio will detect it's a Gradle project
   - It will automatically start syncing Gradle files
   - Wait for the sync to complete (may take 5-10 minutes on first run)
   - If prompted, accept any license agreements

4. **Sync Gradle (if needed)**
   - If sync doesn't start automatically, click "Sync Now" in the notification bar
   - Or go to: File → Sync Project with Gradle Files

5. **Wait for Indexing**
   - Android Studio will index the project files
   - This may take a few minutes
   - You'll see "Indexing..." in the status bar

### Running the App

1. **Set up an Android Virtual Device (AVD)**
   - Click "Device Manager" icon in the toolbar (or Tools → Device Manager)
   - Click "Create Device"
   - Select a device (e.g., "Pixel 5")
   - Select a system image (e.g., "API 34" or "API 33")
   - Click "Finish"

2. **Run the App**
   - Select your AVD from the device dropdown (top toolbar)
   - Click the green "Run" button (▶) or press Shift+F10
   - Wait for the emulator to start (first time may take a few minutes)
   - The app will install and launch automatically

### Troubleshooting

**If Gradle sync fails:**
- Check internet connection (Gradle downloads dependencies)
- Go to: File → Invalidate Caches → Invalidate and Restart
- Check if Java/JDK is installed: File → Project Structure → SDK Location

**If emulator is slow:**
- Enable hardware acceleration in BIOS (Intel VT-x or AMD-V)
- Allocate more RAM to AVD: Tools → AVD Manager → Edit → Show Advanced Settings

**If build errors occur:**
- Make sure Android SDK is installed: Tools → SDK Manager
- Check SDK Platform 34 is installed
- Ensure Kotlin plugin is enabled: File → Settings → Plugins

## Requirements

- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 24+ (API Level 24)
- Kotlin 1.9.0+
- JDK 17 or newer
- Windows 10/11 (64-bit)

