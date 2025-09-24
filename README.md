# RandomUserGenerator

An Android coding test app for Abercrombie & Fitch.  
The app demonstrates fetching and displaying random users using the [randomuser.me](https://randomuser.me) API.

## Features
- Show a random user at the top of the screen.
- Fetch another random user on button press.
- Persist and restore the last shown user.
- Display a list of 10 random users below.
- Navigate to a details screen when selecting any user.
- Error handling with user-friendly messages shown in a Snackbar, including a retry action.


## Architecture
- **MVVM** pattern with `ViewModel`s managing state.
- **Repository pattern** for data access:
    - Remote data via Retrofit.
    - Local persistence via DataStore.
- **Hilt** for dependency injection.
- **Jetpack Compose** for UI.
- **Navigation component** for screen transitions.

## How to Run
1. Clone this repo:
   ```bash
   git clone https://github.com/daniel-schneider/RandomUserGenerator.git
2. Open the project in Android Studio (Giraffe or newer).
3. Make sure JDK 17 is configured.
4. Create or select an emulator (API 28+ recommended).
5. Build and run the project from Android Studio or run `./gradlew installDebug` from the command line.

The app requires an internet connection to fetch users.

## Testing

Unit tests are included for `HomeViewModel`. They use JUnit 4 and the Kotlin coroutines test library to verify that state updates correctly when loading, refreshing, and handling errors.
