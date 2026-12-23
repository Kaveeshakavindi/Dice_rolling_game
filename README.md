# Dice Rolling Game

An Android dice game for one player against the computer, built with Kotlin and Android XML layouts.

## Features

- Roll five dice for the player and five dice for the computer
- Roll and reroll during a round
- Score each roll or let the third roll score automatically
- Select a maximum score of 101, 201, 301, 401, or 501
- Track player and computer scores
- Track wins across rounds and handle tied scores
- About dialog with author and academic integrity information

## Gameplay

1. Open the app and choose **New Game**.
2. Use **Roll** to roll all ten dice.
3. Use **Roll** again to reroll the player's dice.
4. Use **Score** after the first or second roll to keep the player's current dice total.
5. The third roll scores automatically.
6. The first side to reach or pass the selected maximum score wins.

The score target is 101 by default and can be changed with the **set max score** button.

## Requirements

- Android Studio Flamingo or a compatible recent version
- Android SDK 33
- A device or emulator with Android 5.0 (API 19) or newer
- JDK 8 or newer

## Build and Run

Open the repository in Android Studio, allow Gradle sync to finish, and run the `app` configuration on an emulator or Android device.

To build from the command line:

```bash
./gradlew assembleDebug
```

The debug APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## Tests

Run the local unit tests:

```bash
./gradlew test
```

Run the instrumented tests on a connected device or emulator:

```bash
./gradlew connectedAndroidTest
```

## Project Structure

```text
app/src/main/java/com/example/dice_rolling_game/
  MainActivity.kt        # Start screen and About dialog
  NewGameActivity.kt     # Dice rolling, scoring, and game logic

app/src/main/res/layout/
  activity_main.xml      # Start screen layout
  activity_new_game.xml  # Game screen layout
  about_dialog.xml       # About dialog layout
  max_score_popup.xml    # Maximum-score selector layout
```
