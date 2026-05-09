# MainActivity Class Description

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity (App Screen)
*   **Purpose:** This class is responsible for displaying the splash screen when the application starts. Its main task is to show the logo for a few seconds and automatically switch the user to the main element selection screen.
*   **Interaction:** Starts `MainActionActivity` after the delay is complete.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `SPLASH_DELAY` | `int` (static final) | Delay time in milliseconds (4000 ms = 4 sec) | In the `onCreate` method to set up the timer. |

*   **SPLASH_DELAY:** This is a constant that determines how long the user will see the initial screen. Using `static final` ensures that the value won't change during execution.

## 3. Class Methods
### Method: onCreate
*   **Method Type:** `protected`
*   **Return Value:** `void` (returns nothing)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Contains data about the previous state of the screen (if it was recreated). |
*   **What the method does:**
    1.  Calls the base implementation `super.onCreate`.
    2.  Sets the screen layout using `setContentView(R.layout.activity_main)`.
    3.  Creates a `Handler` object and schedules a delayed task via `postDelayed`.
    4.  Inside the task, it creates an `Intent` to transition to `MainActionActivity`, starts it, and closes the current screen using `finish()`.
*   **When called:** Automatically by the Android system when the app is first launched.
*   **What is important to understand:** The `finish()` method is mandatory so that when the "Back" button is pressed, the user does not return to the splash screen but simply closes the app.

## 4. Lifecycle (Activity)
*   **onCreate():** Called when the Activity is created. This is where the timer is initialized and the layout is set.

## 5. Interface Interaction (UI)
*   The layout `R.layout.activity_main` is used. It typically contains a logo image or the app name. Connection is made via `setContentView`.

## 6. Interaction with other components
*   An `Intent` is used—a special "request message" for the system indicating that we want to open `MainActionActivity`.

## 7. General Logic of the Class
The app opens and displays the image from `activity_main.xml`. Exactly after 4 seconds, an "alarm" (Handler) goes off, giving the command: "Open a new screen and close this one."

## 8. Simplified Explanation
**Explanation in simple words:**
Imagine you are going to a theater. `MainActivity` is the beautiful sign or the curtain that hangs before the show starts. It hangs for 4 seconds to let you get ready, and then the curtain rises (`MainActivity` closes), and you see the stage itself (`MainActionActivity`).
