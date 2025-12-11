# Step-by-Step Guide: Opening the Project on Windows

## Step 1: Install Android Studio

1. Go to https://developer.android.com/studio
2. Click "Download Android Studio"
3. Run the downloaded `.exe` installer
4. Follow the installation wizard:
   - Accept the license agreement
   - Choose installation location (default is fine)
   - Select components: **Android Studio**, **Android SDK**, **Android Virtual Device**, **Performance (Intel HAXM)**
5. Click "Install" and wait for completion
6. Click "Finish" and launch Android Studio

## Step 2: First Launch Setup

1. **Welcome Screen Setup:**
   - Choose "Standard" installation type
   - Click "Next" and accept license agreements
   - Click "Finish"
   - Wait for Android Studio to download components (this may take 10-20 minutes)

2. **Create/Import Project:**
   - You'll see the welcome screen after setup completes

## Step 3: Open Your Project

### Method 1: From Welcome Screen
1. On the welcome screen, click **"Open"**
2. Navigate to: `D:\Kotlin Edok`
3. Select the folder and click **"OK"**

### Method 2: From File Menu (if Android Studio is already open)
1. Click **File → Open**
2. Navigate to: `D:\Kotlin Edok`
3. Select the folder and click **"OK"**

## Step 4: Wait for Gradle Sync

1. Android Studio will automatically detect the Gradle project
2. You'll see a notification: "Gradle files have changed since last project sync"
3. Click **"Sync Now"** or wait for automatic sync
4. A progress bar will appear at the bottom showing sync progress
5. **First sync may take 5-15 minutes** - be patient!
   - It's downloading all dependencies
   - You'll see messages like "Downloading..." in the status bar

## Step 5: Verify Project Structure

After sync completes, you should see:
- ✅ No red error messages
- ✅ Project files visible in the left panel (Project view)
- ✅ `app` folder with `src/main/java` and `src/main/res`

## Step 6: Create an Android Virtual Device (Emulator)

1. Click the **Device Manager** icon in the toolbar (phone icon)
   - Or go to: **Tools → Device Manager**

2. Click **"Create Device"**

3. **Select Hardware:**
   - Choose "Pixel 5" or "Pixel 6" (recommended)
   - Click "Next"

4. **Select System Image:**
   - Choose "API 34" (Android 14) or "API 33" (Android 13)
   - If not downloaded, click "Download" next to the version
   - Wait for download to complete
   - Click "Next"

5. **AVD Configuration:**
   - Name: Keep default or change to "Pixel_5_API_34"
   - Click "Finish"

## Step 7: Run the App

1. **Select your device:**
   - In the toolbar, click the device dropdown (next to the run button)
   - Select your AVD (e.g., "Pixel_5_API_34")

2. **Run:**
   - Click the green **▶ Run** button
   - Or press **Shift + F10**

3. **First Launch:**
   - The emulator will start (first time takes 2-5 minutes)
   - You'll see the Android boot animation
   - Once loaded, the app will automatically install and launch

## Common Issues & Solutions

### ❌ "Gradle sync failed"
**Solution:**
- Check your internet connection
- Go to: **File → Invalidate Caches → Invalidate and Restart**
- After restart, sync again

### ❌ "SDK not found"
**Solution:**
- Go to: **Tools → SDK Manager**
- In "SDK Platforms" tab, check "Android 14.0 (API 34)"
- In "SDK Tools" tab, ensure "Android SDK Build-Tools" is checked
- Click "Apply" and wait for installation

### ❌ "Emulator is very slow"
**Solution:**
- Enable virtualization in BIOS (Intel VT-x or AMD-V)
- In AVD Manager → Edit → Show Advanced Settings:
  - Increase RAM: 2048 MB or more
  - Graphics: "Hardware - GLES 2.0"

### ❌ "Cannot resolve symbol" errors
**Solution:**
- Wait for indexing to complete (check status bar)
- Go to: **File → Sync Project with Gradle Files**
- If persists: **File → Invalidate Caches → Invalidate and Restart**

### ❌ "Build failed" errors
**Solution:**
- Check if you have JDK installed:
  - **File → Project Structure → SDK Location**
  - JDK location should be set (usually auto-detected)
- Ensure Kotlin plugin is enabled:
  - **File → Settings → Plugins**
  - Search "Kotlin" and ensure it's checked

## Quick Reference

| Action | Shortcut/Location |
|--------|------------------|
| Open Project | File → Open |
| Sync Gradle | File → Sync Project with Gradle Files |
| Run App | Shift + F10 or ▶ button |
| Device Manager | Tools → Device Manager |
| SDK Manager | Tools → SDK Manager |
| Invalidate Caches | File → Invalidate Caches |

## Next Steps

Once the app is running:
- You'll see the Login screen first
- Click "Войти" to go to Confirmation Code screen
- Enter any 4 digits to proceed to Main screen
- Explore all the screens we created!

## Need Help?

- Android Studio Documentation: https://developer.android.com/studio/intro
- Project is located at: `D:\Kotlin Edok`
- All code is in: `app/src/main/java/com/nutritionhelper/`
- Layouts are in: `app/src/main/res/layout/`











