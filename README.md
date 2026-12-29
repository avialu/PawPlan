# PawPlan

An Android app for sharing the care of your pets at home. Everyone in the household sees who fed the dog, who took it out, and what is coming up.

| Today, for all the pets | One pet and its history | Log a feed or a walk | Vaccinations and grooming |
|---|---|---|---|
| <img src="docs/screenshots/home.png" width="200" alt="Home screen with today's feeds and walks for each pet"> | <img src="docs/screenshots/pet.png" width="200" alt="Pet page with today's counts, next dates and recent activities"> | <img src="docs/screenshots/activity.png" width="200" alt="Form for adding an activity: pet, type, time and note"> | <img src="docs/screenshots/pets.png" width="200" alt="List of pets, each with its next vaccination and grooming dates"> |

The pets and people in the pictures are made up.

## What it does

- **A shared household:** one person creates it and gets a six-character code, and the others join with that code.
- **Daily goals:** each pet has its own number of feeds, and dogs also have walks. The colour shows whether the day is on track.
- **Who did what:** every feed, walk, vaccination and grooming is saved with the time and the name of the person.
- **What is next:** the app works out the next vaccination and grooming from the last one and the interval you chose.
- **Live updates:** a change on one phone shows up on the others.

**Built with:** Kotlin, Jetpack Compose, Material 3, Navigation Compose, coroutines and Flow · Firebase Authentication and Cloud Firestore

## How it is built

- `data/`: models, and one repository for each part of Firebase the app talks to. Firestore listeners become Kotlin `Flow`s.
- `ui/viewmodel/`: one view model per screen, each with a single `StateFlow` that the screen draws.
- `ui/screens/`, `ui/components/`, `ui/navigation/`: the Compose screens. Signing in and the household come first, then the three tabs.

In Firestore, a household holds its members and pets, and each pet holds its activities. Saving an activity also updates the pet's daily count in the same batch, so the home screen reads one document per pet and not the whole history.

## Run it

You need Android Studio and your own free Firebase project.

1. In the [Firebase console](https://console.firebase.google.com), add an Android app with the package name `com.avialu.pawplan`.
2. Turn on email and password sign-in, and create a Firestore database.
3. Download `google-services.json` into `app/`. Git ignores it.
4. Open the project in Android Studio and run `app`.

The activity history on the profile tab needs a Firestore index. The first time you run the app, Logcat shows a warning with a link that creates it.

Security rules are not part of this repo. Before real use, write rules that keep each household's pets and activities to its members.

## Tests

```bash
cp app/google-services.example.json app/google-services.json   # only if you have no real one
./gradlew :app:testDebugUnitTest
```

They cover the dates behind the daily counts and the due dates. GitHub runs them, and builds the app, on every pull request.

## License

[MIT](LICENSE)
