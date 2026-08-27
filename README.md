# Expense Tracker (Android)

A simple budget/expense tracker built with Kotlin + Jetpack Compose + Room.

## Features
- Add income or expense transactions (title, amount, category)
- Auto-calculated balance, total income, total expense
- Persistent storage via Room (SQLite) — survives app restarts
- Delete any transaction
- Single-activity, no internet permission needed

## Project structure
```
ExpenseTracker/
├── build.gradle.kts              # top-level Gradle config
├── settings.gradle.kts
├── gradle.properties
├── gradle/wrapper/gradle-wrapper.properties
└── app/
    ├── build.gradle.kts          # app dependencies (Compose, Room)
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── res/values/strings.xml
        └── java/com/amar/expensetracker/
            ├── MainActivity.kt        # UI (Compose)
            ├── ExpenseViewModel.kt    # state + business logic
            └── data/
                ├── Expense.kt          # Room entity
                ├── ExpenseDao.kt       # Room DAO
                ├── ExpenseDatabase.kt  # Room database
                └── ExpenseRepository.kt
```

## Build & run
See the step-by-step instructions provided alongside this project.
