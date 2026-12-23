# Yakan Club

An Android app for managing the members of a club, written in Kotlin with Firebase.

<img src="app/src/main/res/drawable/logo.jpg" alt="Yakan Club logo" width="220">

## Features

- Sign up, log in and reset a password by email with Firebase Authentication
- User profiles stored in Cloud Firestore
- Add, edit and delete members, with a confirmation before deleting
- Membership type, join date, renewal date and fee for each member
- Animated splash screen and bottom navigation

## Built with

Kotlin, XML layouts, Fragments, RecyclerView, Material Components, Firebase Authentication, Cloud Firestore

## Run it

1. Clone the repository and open it in Android Studio.
2. Create a Firebase project and add an Android app with the package name `com.example.yakannnn`.
3. Turn on Email/Password sign-in and create a Firestore database.
4. Download `google-services.json` and put it in the `app/` folder.
5. Run the app on a device or emulator with Android 7.0 or later.

## Limitations

The member list is kept in memory and starts with sample data, so changes are lost when the app closes. Saving members to Firestore is the next step.
