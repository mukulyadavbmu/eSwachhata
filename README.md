# eSwachta

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" alt="eSwachta logo" width="120">
</p>

<p align="center">
  <strong>A native Android application for simplifying responsible e-waste discovery and submission.</strong>
</p>

eSwachta is a Java-based Android app developed for an academic Mobile Application Development project. It provides email/password authentication, an e-waste product submission form, address collection with device location support, gallery image previews, nearby recycler/facility shortcuts, and Firebase-backed data storage.

## Features

- Firebase email/password registration and login
- Persistent sign-in state and logout
- User profile storage
- Address entry with location permission and GPS support
- E-waste product name, description, price, and date entry
- Product listings loaded from Firebase Firestore
- Gallery image selection and preview
- Google Maps shortcuts for recycler/facility locations
- Navigation drawer with Home, Facility, and Logout options

## Screenshots

> Add screenshots of the intro, login, registration, product form, and home screens to this section for a more complete project showcase.

## Tech Stack

| Category | Technology |
| --- | --- |
| Language | Java |
| Platform | Android |
| Minimum SDK | API 28 (Android 9) |
| Target SDK | API 34 (Android 14) |
| UI | XML layouts, Material Components, View Binding |
| Navigation | AndroidX Navigation |
| Authentication | Firebase Authentication |
| Database | Firebase Realtime Database and Cloud Firestore |
| Location | Android Location Manager |
| Build System | Gradle with Android Gradle Plugin 8.3.2 |

## Firebase Data

The app currently interacts with the following Firebase collections and paths:

| Firebase path | Purpose |
| --- | --- |
| `Users/{uid}` | Realtime Database user profile |
| `usersInfo/{email}` | Firestore registration and address details |
| `productCollection/{name}` | Firestore product submissions |

The Firebase configuration file is included as `app/google-services.json`. For your own Firebase project, replace it with the configuration downloaded from the Firebase console.

## Getting Started

### Prerequisites

- Android Studio with an Android SDK for API 34
- JDK 17
- An Android emulator or physical device running Android 9 (API 28) or newer
- A Firebase project

### Clone the Repository

```bash
git clone https://github.com/mukulyadavbmu/eSwachhata
cd eSwachta-Mobile-Application-main
```

### Open in Android Studio

1. Open Android Studio.
2. Select **Open** and choose the project directory.
3. Allow Gradle to finish syncing.
4. Create or select an emulator with API 28 or higher.
5. Run the `app` configuration.

### Firebase Configuration

1. Create a Firebase project at [Firebase Console](https://console.firebase.google.com/).
2. Register an Android app with the package name:

   ```text
   com.example.eswachta
   ```

3. Download `google-services.json`.
4. Replace `app/google-services.json` with the downloaded file.
5. Enable **Email/Password** under **Firebase Authentication**.
6. Create a Realtime Database and Cloud Firestore database.
7. Configure suitable development rules and test authentication before using the app.

### Build from the Command Line

Windows:

```bat
gradlew.bat assembleDebug
```

Linux/macOS:

```bash
./gradlew assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Running the App

1. Launch the app to reach the introduction screen.
2. Continue to the login screen.
3. Register a new account or sign in with an existing account.
4. Enter the address and precise-location information during registration.
5. Open the home screen to view product submissions.
6. Use the floating action button to create a product listing.
7. Select up to three images as previews.
8. Open the Facility section to launch supported recycling locations in Google Maps.

> Grant location and storage/gallery permission when prompted.

## Project Structure

```text
app/src/main/
|-- java/com/example/eswachta/
|   |-- IntroPage.java
|   |-- MainActivity.java
|   |-- registerPage.java
|   |-- selectAddress.java
|   |-- HomeScreen.java
|   |-- productForm.java
|   |-- uploadFiles.java
|   |-- GPSTracker.java
|   |-- ProductAdapter.java
|   `-- ui/
|-- res/
|   |-- layout/
|   |-- drawable/
|   |-- mipmap/
|   |-- menu/
|   `-- navigation/
`-- AndroidManifest.xml
```

## Current Limitations

- Gallery selections are displayed as previews; they are not uploaded to Firebase Storage.
- Settings is currently a placeholder.
- The product date is collected in the UI but is not included in the existing Firestore product map.
- Firebase data and security rules must be configured for each developer/environment.
- Some registration flows contain duplicated account/address data paths and should be consolidated before production use.
- This project is intended for learning and prototyping, not as a production-ready waste-management system.

## Testing

Run unit tests:

```bat
gradlew.bat test
```

Run connected Android instrumentation tests:

```bat
gradlew.bat connectedAndroidTest
```

Start an emulator or connect a device before running the connected test command.

## Security Notes

- Do not commit real API secrets or private service credentials.
- Review and restrict Firebase Authentication and database rules before sharing or deploying the app.
- Use AndroidX and Firebase permission checks at runtime for location and media access.
- Remove build outputs and IDE/Firebase configuration containing environment-specific information from public repositories if appropriate.

## Contributing

Contributions are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Keep changes focused and Android-friendly.
4. Run Gradle tests/builds before submitting.
5. Open a pull request with a clear summary and screenshots when UI changes are involved.

## License

No license file is currently included. Add a `LICENSE` file before distributing the project as open source.
