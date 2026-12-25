# HealthyBites

HealthyBites is an Android mobile application for ordering healthy food. The app provides a seamless food ordering experience with user authentication, menu browsing, shopping cart management, order history tracking, and user profile management.

## Features

- **User Authentication**: Secure login and registration using Firebase Authentication
- **Menu Browsing**: Browse through a variety of healthy food options
- **Shopping Cart**: Add items to cart and manage your order before checkout
- **Order History**: View your past orders and order details
- **User Profile**: Manage your account information and preferences
- **Firebase Integration**: Backend powered by Firebase for authentication and data storage

## Technology Stack

- **Language**: Kotlin
- **Minimum SDK**: API 24 (Android 7.0 Nougat)
- **Target SDK**: API 36
- **Architecture Components**:
  - ViewBinding
  - LiveData
  - ViewModel
  - Lifecycle-aware components
- **Backend**:
  - Firebase Authentication
  - Firebase Firestore (Database)
  - Firebase Analytics
- **Libraries**:
  - Material Design Components
  - Glide (Image loading)
  - AndroidX Core KTX
  - Google Credentials/Sign-in

## Prerequisites

Before you begin, ensure you have the following installed:

- [Android Studio](https://developer.android.com/studio) (latest version recommended)
- JDK 11 or higher
- Android SDK with API level 36
- Git

## Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/nonoleekr/HealthyBites.git
cd HealthyBites
```

### 2. Firebase Configuration

1. Go to the [Firebase Console](https://console.firebase.google.com/)
2. Create a new project or select an existing one
3. Add an Android app to your Firebase project
   - Package name: `com.example.healthybites`
4. Download the `google-services.json` file
5. Place the `google-services.json` file in the `app/` directory

### 3. Enable Firebase Services

In your Firebase Console, enable the following services:

- **Authentication**: Enable Email/Password sign-in method
- **Firestore Database**: Create a database in production or test mode
- **Analytics**: (Optional) Already configured

### 4. Open in Android Studio

1. Launch Android Studio
2. Select "Open an existing project"
3. Navigate to the cloned repository and select the root folder
4. Wait for Gradle to sync and download dependencies

### 5. Build and Run

1. Connect an Android device or start an emulator
2. Click the "Run" button (green play icon) or press `Shift + F10`
3. Select your target device
4. The app will build and install automatically

## Project Structure

```
HealthyBites/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/healthybites/
│   │   │   │   ├── activities/      # All activity classes
│   │   │   │   │   ├── LoginActivity.kt
│   │   │   │   │   ├── RegisterActivity.kt
│   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   ├── CartActivity.kt
│   │   │   │   │   ├── HistoryActivity.kt
│   │   │   │   │   └── ProfileActivity.kt
│   │   │   │   ├── adapters/        # RecyclerView adapters
│   │   │   │   ├── models/          # Data models
│   │   │   │   └── utils/           # Utility classes
│   │   │   ├── res/                 # Resources (layouts, drawables, etc.)
│   │   │   └── AndroidManifest.xml
│   │   ├── androidTest/             # Instrumented tests
│   │   └── test/                    # Unit tests
│   ├── build.gradle.kts
│   └── google-services.json         # Firebase configuration (not tracked in git)
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Running the Tests

```bash
./gradlew testDebugUnitTest
```

On Windows, use `gradlew.bat testDebugUnitTest`. These are unit tests: they check the cart totals, the saved order and the account form rules on your computer, without a phone or emulator. You still need `app/google-services.json` in place, because the build reads it.

GitHub runs the same tests and builds the debug app for every pull request (`.github/workflows/tests.yml`), using a stand-in Firebase file.

## Building for Release

To create a release build:

1. Generate a signed APK or App Bundle:
   - In Android Studio: `Build > Generate Signed Bundle / APK`
2. Follow the wizard to create a keystore or use an existing one
3. Select the release build variant
4. The signed APK/AAB will be generated in `app/release/`

## Troubleshooting

### Gradle Sync Issues
- Make sure you have a stable internet connection
- Try `File > Invalidate Caches / Restart`
- Ensure you're using the correct JDK version (11+)

### Firebase Connection Issues
- Verify `google-services.json` is in the correct location (`app/` directory)
- Check that the package name matches: `com.example.healthybites`
- Ensure Firebase services are enabled in the console

### Build Errors
- Clean the project: `Build > Clean Project`
- Rebuild: `Build > Rebuild Project`
- Check that all dependencies are downloaded

## Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/new-feature`
3. Commit your changes: `git commit -m 'Add new feature'`
4. Push to the branch: `git push origin feature/new-feature`
5. Submit a pull request

## License

This project is part of a personal portfolio. All rights reserved.

## Contact

- Developer: nonoleekr
- Repository: [https://github.com/nonoleekr/HealthyBites](https://github.com/nonoleekr/HealthyBites)

---

**Note**: Remember to never commit your `google-services.json` file to version control as it contains sensitive Firebase configuration.
