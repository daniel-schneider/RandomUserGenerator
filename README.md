# RandomUserGenerator

An Android coding test app for Abercrombie & Fitch.  
The app demonstrates fetching and displaying random users using the [randomuser.me](https://randomuser.me) API.

## Features
- Show a random user at the top of the screen.
- Fetch another random user on button press.
- Persist and restore the last shown user.
- Display a list of 10 random users below.
- Navigate to a details screen when selecting any user.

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