# UOL FitZone

![Android](https://img.shields.io/badge/Android-Java-3DDC84?logo=android&logoColor=white)
![minSdk](https://img.shields.io/badge/minSdk-24-0F766E)
![targetSdk](https://img.shields.io/badge/targetSdk-36-0F766E)
![Material 3](https://img.shields.io/badge/Material-3-757575?logo=materialdesign&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-9.4.1-02303A?logo=gradle&logoColor=white)
![Unit tests](https://img.shields.io/badge/unit%20tests-2%20passing-2E9D57)

The first version of a members app for the UOL Sports Complex. The complex has a gym, a swimming pool, a cricket ground and squash courts, and until now members signed a paper register at the reception. With this app a new member signs up with their name, SAP ID, email and password, signs in, and then sees a welcome screen, the list of facilities and a profile card with their FitZone member ID that they can show at the reception.

I built it in Java for the Lab Evaluation (10 marks, CLO-4) of Mobile Application Development (CS02310), Fall 2026, Section S.

Abu Huraira, SAP ID 70145777, Section S

<p>
  <img src="docs/screenshots/02_splash.jpg" width="160" alt="Splash screen">
  <img src="docs/screenshots/09_signup_filled.jpg" width="160" alt="Sign Up screen">
  <img src="docs/screenshots/13_home.jpg" width="160" alt="Home tab">
  <img src="docs/screenshots/16_facilities.jpg" width="160" alt="Facilities tab">
  <img src="docs/screenshots/17_profile.jpg" width="160" alt="Profile tab">
</p>

## Tasks and where each one lives

| Task | Marks | What was asked | Where it is |
|---|---|---|---|
| 1. Splash screen and app icon | 1.5 | `SplashActivity` as the LAUNCHER, logo fading in with an `AlphaAnimation` of 1.5 s, Sign In opened after 3 s with `Handler.postDelayed()` and `finish()`, own launcher icon made with Image Asset | `SplashActivity.java`, `activity_splash.xml`, `mipmap-*/ic_launcher*`, `AndroidManifest.xml` |
| 2. Sign Up with wave UI | 2 | `activity_signup.xml` in a `FrameLayout` with a getwaves.io wave at the top and bottom, five `EditText`s, checks for empty fields, an 8 digit SAP ID and matching passwords, data sent back with `putExtra()`, Toast "Account created" and `finish()` | `SignUpActivity.java`, `activity_signup.xml`, `wave_top.xml`, `wave_bottom.xml` |
| 3. Sign In with intent data | 1.5 | Email and password, Sign In button, "New member? Sign Up" link, account read with `getStringExtra()`, "Please sign up first" and "Invalid email or password" messages, member data passed to `MainActivity` with `putExtra()` | `SignInActivity.java`, `activity_signin.xml` |
| 4. Java fundamentals | 1 | `Member` class with private `name`, `sapId`, `email`, a constructor, getters and `getMemberId()` returning `"FZ-" + sapId`; facilities stored in an `ArrayList<String>` and printed with a for-each loop | `Member.java`, `FacilitiesFragment.java`, `MemberTest.java` |
| 5. Bottom navigation bar | 2 | `FrameLayout` container above a `BottomNavigationView` that uses `res/menu/bottom_nav_menu.xml`, a `loadFragment(Fragment)` method, `setOnItemSelectedListener`, Home shown first, badge 4 on Facilities with `getOrCreateBadge()` | `MainActivity.java`, `activity_main.xml`, `bottom_nav_menu.xml` |
| 6. Fragment content | 1.5 | Home says "Welcome, name!" and its banner moves to the next of three pictures on each tap; Facilities shows the Task 4 list; Profile reads a `Bundle` with `getArguments()`, creates a `Member` and shows the name, email and member ID | `HomeFragment.java`, `FacilitiesFragment.java`, `ProfileFragment.java` and their layouts |
| 7. Activity lifecycle | 0.5 | All seven callbacks of `MainActivity` logged with `Log.d("FitZone", ...)` | `MainActivity.java` |

## Tech stack

| Item | Version |
|---|---|
| Language | Java 11 |
| Android Gradle Plugin | 9.2.1 |
| Gradle | 9.4.1 |
| compileSdk / targetSdk / minSdk | 36.1 / 36 / 24 |
| AppCompat | 1.8.0 |
| Material Components | 1.14.0, Material Design 3 (`TextInputLayout`, `MaterialButton`, `MaterialCardView`, `Chip`, `BottomNavigationView`, `BadgeDrawable`) |
| Typeface | Inter (SIL Open Font License), bundled in `res/font` |
| Tests | JUnit 4.13.2 |

The app has no database and no internet permission. The account lives only inside the intents that carry it from screen to screen, which is what the lab asks for.

## Screen flow and data passing

```mermaid
flowchart LR
    S["SplashActivity<br/>logo fades in"] -- "3 s, finish()" --> I["SignInActivity"]
    I -- "New member? Sign Up" --> U["SignUpActivity<br/>wave UI, 5 fields"]
    U -- "putExtra(name, sapId,<br/>email, password)<br/>Toast + finish()" --> I
    I -- "match: putExtra(name,<br/>sapId, email)" --> M["MainActivity<br/>BottomNavigationView"]
    M --> H["HomeFragment"]
    M --> F["FacilitiesFragment"]
    M --> P["ProfileFragment"]
```

Inside the main screen the same `Bundle` goes to every fragment:

```mermaid
flowchart TB
    A["getIntent().getStringExtra()<br/>name, sapId, email"] --> B["memberBundle<br/>(Bundle)"]
    B -- "setArguments()" --> H["HomeFragment<br/>Welcome, name!"]
    B -- "setArguments()" --> P["ProfileFragment<br/>new Member(name, sapId, email)"]
    B -- "setArguments()" --> F["FacilitiesFragment<br/>ArrayList + for-each"]
    P --> ID["getMemberId()<br/>FZ-12345678"]
```

## How the app is put together

```mermaid
classDiagram
    class SplashActivity {
        onCreate()
    }
    class SignUpActivity {
        -EditText etName
        -EditText etSapId
        -EditText etEmail
        -EditText etPassword
        -EditText etConfirmPassword
        -signUp()
    }
    class SignInActivity {
        -String savedName
        -String savedSapId
        -String savedEmail
        -String savedPassword
        -signIn()
    }
    class MainActivity {
        -Bundle memberBundle
        -loadFragment(Fragment)
        onCreate()
        onStart()
        onResume()
        onPause()
        onStop()
        onRestart()
        onDestroy()
    }
    class HomeFragment {
        -int[] banners
        -String[] captions
        -int current
    }
    class FacilitiesFragment
    class ProfileFragment
    class Member {
        -String name
        -String sapId
        -String email
        +getName() String
        +getSapId() String
        +getEmail() String
        +getMemberId() String
    }
    SplashActivity --> SignInActivity
    SignInActivity --> SignUpActivity
    SignUpActivity --> SignInActivity
    SignInActivity --> MainActivity
    MainActivity --> HomeFragment
    MainActivity --> FacilitiesFragment
    MainActivity --> ProfileFragment
    ProfileFragment ..> Member : creates
```

| File | What it does |
|---|---|
| `SplashActivity.java` | Starts a 1500 ms `AlphaAnimation` from 0 to 1 on the logo and the app name, then posts a 3000 ms `Runnable` on a main-thread `Handler` that opens Sign In and calls `finish()` |
| `SignUpActivity.java` | Reads the five fields, marks every problem with `setError()` (empty field, SAP ID length not 8, passwords not equal), and only when all checks pass sends the four values to Sign In |
| `SignInActivity.java` | Reads the account from `getIntent()` in `onCreate()`. A null email means no one signed up yet. A match opens `MainActivity` with the name, SAP ID and email |
| `MainActivity.java` | Puts the intent data into one `Bundle`, adds the badge, swaps fragments with `replace()` inside `loadFragment()`, and logs the seven lifecycle callbacks |
| `HomeFragment.java` | Shows the welcome text and keeps an index into an `int[]` of three drawables. Each tap moves the index forward and wraps to 0 after the last picture |
| `FacilitiesFragment.java` | Fills an `ArrayList<String>` with the four facilities and joins them into one string with a for-each loop, one per line |
| `ProfileFragment.java` | Builds a `Member` from the `Bundle` and shows its name, email and `getMemberId()` on a member card |
| `Member.java` | Plain Java model with private fields, a constructor and getters |

### Two details worth knowing

Sign Up sends its data with `FLAG_ACTIVITY_CLEAR_TOP`. Sign In is already open underneath Sign Up, so the flag closes the old Sign In and opens a fresh one that receives the new intent. The back stack never holds two Sign In screens, and `getStringExtra()` in `onCreate()` always sees the newest account.

`MainActivity` only loads `HomeFragment` when `savedInstanceState == null`. After a rotation Android restores the fragment that was open, together with its arguments, so the member stays on the tab they were using.

## Testing

I ran every path on a Pixel 9 emulator running API 37.

| Test | Input | Result |
|---|---|---|
| Splash timing | open the app | logo fades in, Sign In opens after 3 s, Back does not return to the splash |
| Sign in without an account | tap Sign In straight away | Toast "Please sign up first" |
| Empty Sign Up | tap Sign Up with nothing typed | error mark on all five fields |
| Short SAP ID | `1234567` | "SAP ID must be exactly 8 digits" |
| Long SAP ID | `123456789` | "SAP ID must be exactly 8 digits" |
| Passwords differ | `fit123` and `fit999` | "Passwords do not match" |
| Valid Sign Up | Ali Khan, 12345678, ali@uol.edu.pk, fit123 twice | Toast "Account created", back on Sign In, one Sign In in the back stack |
| Wrong password | ali@uol.edu.pk, wrong1 | Toast "Invalid email or password" |
| Correct sign in | ali@uol.edu.pk, fit123 | Main screen, "Welcome, Ali Khan!", badge 4 on Facilities |
| Banner | tap the picture 3 times | Gym, Swimming Pool, Cricket Ground, then Gym again |
| Profile | open the Profile tab | Ali Khan, ali@uol.edu.pk, FZ-12345678 |
| Rotation | rotate on the Profile tab | same tab and same data after the activity is recreated |
| Lifecycle | minimise, reopen, press Back | log below |
| Unit tests | `./gradlew testDebugUnitTest` | 2 of 2 pass (`MemberTest`) |

### Splash and launcher icon (Task 1)

<p>
  <img src="docs/screenshots/01_splash_fading.jpg" width="190" alt="Logo fading in">
  <img src="docs/screenshots/02_splash.jpg" width="190" alt="Splash fully visible">
  <img src="docs/screenshots/19_launcher_icon.jpg" width="190" alt="FitZone icon in App info">
</p>

### Sign Up checks (Task 2)

<p>
  <img src="docs/screenshots/05_signup_empty.jpg" width="190" alt="Empty Sign Up form">
  <img src="docs/screenshots/06_signup_all_empty_errors.jpg" width="190" alt="All fields empty">
  <img src="docs/screenshots/07_signup_sap_id_error.jpg" width="190" alt="SAP ID not 8 digits">
  <img src="docs/screenshots/08_signup_password_mismatch.jpg" width="190" alt="Passwords do not match">
</p>
<p>
  <img src="docs/screenshots/09_signup_filled.jpg" width="190" alt="Valid Sign Up form">
  <img src="docs/screenshots/10_account_created_toast.jpg" width="190" alt="Account created toast">
</p>

### Sign In (Task 3)

<p>
  <img src="docs/screenshots/03_signin.jpg" width="190" alt="Sign In screen">
  <img src="docs/screenshots/04_signin_no_account_toast.jpg" width="190" alt="Please sign up first">
  <img src="docs/screenshots/11_signin_invalid_toast.jpg" width="190" alt="Invalid email or password">
  <img src="docs/screenshots/12_signin_filled.jpg" width="190" alt="Correct details">
</p>

### Main screen and fragments (Tasks 4, 5 and 6)

<p>
  <img src="docs/screenshots/13_home.jpg" width="190" alt="Home with the gym banner">
  <img src="docs/screenshots/14_home_banner_pool.jpg" width="190" alt="Banner after one tap">
  <img src="docs/screenshots/15_home_banner_cricket.jpg" width="190" alt="Banner after two taps">
</p>
<p>
  <img src="docs/screenshots/16_facilities.jpg" width="190" alt="Facilities list">
  <img src="docs/screenshots/17_profile.jpg" width="190" alt="Profile card">
</p>

### Lifecycle in Logcat (Task 7)

Filter Logcat by `tag:FitZone`. This run signs in, presses Home, opens the app again from the launcher and then presses Back:

<img src="docs/screenshots/18_logcat_lifecycle.png" width="760" alt="Logcat showing the seven lifecycle callbacks">

## Design notes

FitZone is meant to feel like the members' card of a sports club, so the look is built from three things: a deep night emerald (`#041C18` to `#0F5C4D`), a gold accent (`#D4A64A`) and the line markings of a playing field. The splash puts the logo inside the centre circle of a pitch, every tab header carries a corner of the halfway line, and the dark cards have gold stripes like a club pass. All colours live in `colors.xml`.

### Material Design 3

The theme extends `Theme.Material3.Light.NoActionBar` and fills in the M3 colour roles (primary, secondary, containers, surfaces, outline), so every component picks up the brand colours by itself.

| M3 component | Where |
|---|---|
| Outlined text field (`TextInputLayout` + `TextInputEditText`) with floating label and leading icon | all fields on Sign In and Sign Up, plus a show/hide toggle on the Sign In password |
| Filled button (`MaterialButton`) | Sign In and Sign Up |
| Elevated card (`MaterialCardView`) | the form card, the Home banner, the facilities card, the member card |
| Outlined card | the four numbered facility tiles on Home |
| Assist chip (`Chip`) | the facility count and the MEMBER label |
| Navigation bar with active indicator and badge | the bottom tabs |
| Type scale roles (`textAppearanceHeadlineMedium`, `BodyLarge`, `LabelMedium` and others) | all text |

The redesign only touched XML. `TextInputEditText` is still an `EditText`, `MaterialButton` is still a `Button` and `Chip` is still a `TextView`, so the Java code and its `findViewById` calls stayed exactly the same, and `setError()` still marks the wrong fields. The badge colour comes from a small theme overlay on the navigation bar rather than from code.

### Type

Everything is set in Inter, the open typeface closest to the system fonts on Apple devices. Headlines are bold with slightly tight letter spacing and use sentence case. Buttons are semibold at 17sp. Small gold labels above titles use wide letter spacing.

### Drawables

The two waves are getwaves.io SVG paths converted to vector drawables. Each one has three layers: a soft emerald wave behind, a dark gradient wave in front and a thin gold line along its edge. They are stretched across the screen with `scaleType="fitXY"`. The logo, the field markings, the adaptive launcher icon and the three banner pictures are vector drawables too, so they stay sharp on every screen density. The launcher icon also has PNG versions in every `mipmap` folder for Android 7.

The Splash, Sign In and Sign Up screens draw behind the status bar, so the dark wave fills it. Their `ScrollView` uses `fitsSystemWindows`, which keeps the form clear of the status bar and lets it scroll above the keyboard.

## Running the project

1. Clone the repository and open the folder in Android Studio (Panda or newer).
2. Wait for the Gradle sync to finish. Android Studio writes its own `local.properties` with your SDK path.
3. Start an emulator or connect a phone with USB debugging, then press Run.
4. Tap "New member? Sign Up", create an account, then sign in with the same email and password.

From the command line:

```
./gradlew assembleDebug          # builds app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest      # runs MemberTest
./gradlew installDebug           # installs on the connected device
```

## Project structure

```
FitZone_70145777/
├── app/
│   ├── build.gradle.kts                    app module: SDK levels and dependencies
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml         four activities, SplashActivity is the LAUNCHER
│       │   ├── ic_launcher-playstore.png   512 px icon from Image Asset
│       │   ├── java/com/example/fitzone/
│       │   │   ├── SplashActivity.java     Task 1
│       │   │   ├── SignUpActivity.java     Task 2
│       │   │   ├── SignInActivity.java     Task 3
│       │   │   ├── Member.java             Task 4
│       │   │   ├── MainActivity.java       Tasks 5 and 7
│       │   │   ├── HomeFragment.java       Task 6
│       │   │   ├── FacilitiesFragment.java Tasks 4 and 6
│       │   │   └── ProfileFragment.java    Task 6
│       │   └── res/
│       │       ├── layout/                 3 activity screens, main screen, 3 fragments
│       │       ├── menu/bottom_nav_menu.xml
│       │       ├── drawable/               waves, logo, field markings, banners, icons, backgrounds
│       │       ├── color/                  colour state lists for the tabs and text fields
│       │       ├── font/                   Inter in four weights
│       │       ├── mipmap-*/               launcher icon for every density
│       │       ├── values/                 colors, strings, themes and widget styles
│       │       └── values-v31/themes.xml   Android 12+ launch screen colour
│       └── test/java/com/example/fitzone/
│           └── MemberTest.java             checks getMemberId() and the getters
├── docs/screenshots/                       emulator screenshots used above
├── gradle/libs.versions.toml               library and plugin versions
├── build.gradle.kts
└── settings.gradle.kts
```
