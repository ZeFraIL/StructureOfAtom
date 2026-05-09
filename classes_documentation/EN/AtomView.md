# AtomView Class Description

## 1. General Information
*   **Class Name:** `AtomView`
*   **Type:** Custom View (User Graphic Component)
*   **Purpose:** This is the canvas on which the application draws a live atom model. It is responsible for rendering the nucleus, orbits, and animating electron movement.
*   **Interaction:** Placed inside `AtomVisualizerActivity`, it receives data from `ElectronConfigurator` and `ElementData`.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `nucleusPaint`, `electronPaint`, etc. | `Paint` | Drawing tools (color, style, line thickness) | In the `onDraw` method. |
| `animator` | `ValueAnimator` | Mechanism that changes the electron rotation angle to create animation | In `init` and for controlling movement. |
| `currentAngle` | `float` | The current rotation angle of electrons at a given moment | In `onDraw` to calculate X and Y coordinates of electrons. |

*   **Paint:** These are the program's "brushes." Each brush is set to its own color (red for protons, blue for electrons).
*   **ValueAnimator:** A timer that, 60 times a second, says: "The angle has changed, redraw the picture!".

## 3. Class Methods
### Method: onDraw
*   **Method Type:** `protected`
*   **Parameters:** `Canvas canvas` (drawing canvas).
*   **What the method does:**
    1.  Finds the center of the screen.
    2.  Draws the nucleus and randomly scattered protons and neutrons inside it.
    3.  Draws the orbit circles.
    4.  Calculates each electron's position on its orbit based on the current time (angle) and draws them.
*   **When called:** Every time the image needs updating (due to animation or data changes).

### Method: setAtomicNumber
*   **Method Type:** `public`
*   **What the method does:** Receives the element number, determines the nuclear composition, and requests the electron configuration. It then calls `invalidate()`, forcing the component to redraw itself.

### Method: onTouchEvent
*   **Method Type:** `public`
*   **What the method does:** Monitors user touches. If the nucleus is clicked, the animation pauses, and a window appears with information about the number of protons and neutrons.

## 5. Interface Interaction (UI)
The class itself is an interface element. It uses the system "Canvas" to draw geometric shapes.

## 7. General Logic of the Class
Upon startup, an infinite timer (`animator`) is turned on. It constantly updates the `currentAngle` variable. The `onDraw` method uses this angle to calculate, via trigonometric formulas (sine and cosine), where an electron should be located at that moment. As a result, we see smooth rotation.

## 8. Simplified Explanation
**Explanation in simple words:**
`AtomView` is like an artist who very quickly (many times per second) redraws the same picture, slightly moving the electrons in a circle. Because of this speed, it looks to us like the electrons are actually flying in their orbits, like planets around the Sun.
