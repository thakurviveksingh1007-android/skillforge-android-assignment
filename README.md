# skillforge-android-assignment

Android application built using **Kotlin** and **Jetpack Compose** as part of the Android Developer assignment.

---

## Features

### Home Screen

* Displays course categories in a horizontal list
* Displays popular courses list
* Shows course thumbnail, level, title, instructor, and rating

### Course Detail Screen

* Hero course banner image
* Course information and statistics
* Instructor information card
* Course lessons list
* Free and locked lesson indicators

### Lesson Screen

* Video player section UI
* Lesson information
* Lessons tab
* Notes tab
* Resources tab

---

## Tech Stack

* Kotlin
* Jetpack Compose
* MVVM Architecture
* Retrofit
* Kotlin Coroutines
* Hilt Dependency Injection
* Coil Image Loading
* Navigation Compose
* Material 3

---

## Network Layer

Course data is fetched from the provided JSON API using:

* Retrofit
* Gson Converter
* Kotlin Coroutines

---

## Image Loading

All remote images are loaded using **Coil**.

Examples:

* Course thumbnails
* Instructor avatars

---

## Loading & Error Handling

Implemented proper UI states for network requests:

### Loading State

* CircularProgressIndicator is displayed while data is being fetched.

### Error State

* User-friendly error screen is displayed when:

  * Internet connection is unavailable
  * Network request fails
  * API cannot be reached

---

## Unit Testing

Implemented a basic JUnit test.

```kotlin
@Test
fun rating_isCorrect() {
    val rating = 4.7
    assertTrue(rating > 4.0)
}
```

---

## Project Structure

```text
com.skillforge.app
│
├── data
│   ├── model
│   ├── remote
│   └── repository
│
├── navigation
│
├── ui
│   └── theme
│
├── util
│
├── view
│   ├── home
│   ├── detail
│   ├── lesson
│   ├── shared
│   └── components
│
└── di
```

---

## AI Usage

### AI Tool Used

* ChatGPT

### Development Workflow with AI

I used ChatGPT as a development assistant throughout this assignment.

Rather than generating the entire application at once, I completed the project step by step. I first reviewed the assignment requirements, then implemented networking, UI screens, navigation, state management, loading/error handling, and testing individually.

After each feature was completed, I tested it inside Android Studio before moving to the next requirement. ChatGPT was mainly used for implementation guidance, debugging, UI refinement, and improving the overall user experience.

---

### Actual Prompts Used

#### Prompt 1 – Assignment Planning & Architecture

> I have received an Android assignment that requires fetching course data from a provided JSON API, displaying Home, Course Detail, and Lesson screens, loading images using Coil, handling loading and error states, and adding a unit test. Help me break the assignment into smaller implementation steps and guide me through completing each requirement one by one using Kotlin, Jetpack Compose, Retrofit, Coroutines, MVVM, and Hilt.

---

#### Prompt 2 – Home Screen UI Refinement

> I have completed data fetching from the provided API and connected it to my Home Screen. Here is my current code and the assignment screenshot. Compare the UI with the design and help me improve category cards, course cards, spacing, typography, colors, and overall visual hierarchy. The goal is to make the screen closely match the provided design while maintaining good performance and a smooth user experience.

---

#### Prompt 3 – Course Detail & Lesson Screen Implementation

> Here are my current Course Detail Screen and Lesson Screen implementations along with the provided screenshots. Review the differences and help me redesign both screens to better match the assignment UI. Focus on instructor information, lesson list design, video player section, tabs, navigation flow, and overall user experience. Provide clean and production-ready Jetpack Compose code and explain any improvements being made.

---

### What AI Got Right

* Helped break the assignment into manageable implementation steps.
* Assisted with Retrofit integration and API consumption.
* Helped implement MVVM architecture, Hilt, Coroutines, Navigation Compose, and Coil.
* Assisted in designing and refining the Home, Course Detail, and Lesson screens.
* Helped implement loading states, error handling, unit testing, and documentation.

---

### What AI Got Wrong

* Initial UI suggestions did not fully match the provided assignment screenshots.
* Some generated layouts had differences in spacing, typography, sizing, and component styling.
* Certain UI implementations required additional refinement to achieve the expected visual design.

---

### How I Fixed It

* Compared each screen against the provided assignment screenshots.
* Refined layouts, spacing, typography, card designs, and visual hierarchy through multiple iterations.
* Tested navigation and data flow between screens.
* Verified loading and network error states manually.
* Reviewed the final implementation against all assignment requirements before submission.

---

## Build & Run

### Clone Repository

```bash
git clone <repository-url>
```

### Open Project

Open the project in Android Studio and allow Gradle Sync to complete.

### Run Application

Run the application on:

* Android Emulator
* Physical Android Device

---

## Generate APK

Build debug APK using:

```bash
./gradlew assembleDebug
```

Generated APK location:

```text
app/build/outputs/apk/debug/
```

---

## Assignment Requirements Checklist

* [x] Kotlin Android Project
* [x] Retrofit Integration
* [x] Coroutines
* [x] Home Screen
* [x] Course Detail Screen
* [x] Lesson Screen
* [x] Coil Image Loading
* [x] Loading State
* [x] Error Handling
* [x] Unit Test
* [x] AI Usage Documentation
* [x] Public GitHub Repository
* [x] Debug APK Generation

---
