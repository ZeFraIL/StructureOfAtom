# OrbitalCellView Class Description

## 1. General Information
*   **Class Name:** `OrbitalCellView`
*   **Type:** Custom View (User Graphic Component)
*   **Purpose:** This class is responsible for rendering a single quantum cell. It draws a square frame and, inside it, one or two arrows pointing up or down, symbolizing electrons and their spins.
*   **Interaction:** Used as a list item in `OrbitalAdapter`.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `electronCount` | `int` | Number of electrons in the cell (0, 1, or 2) | In the `onDraw` method to decide which arrows to draw. |
| `boxPaint`, `arrowPaint` | `Paint` | Tools for drawing frames and arrows | In the `onDraw` method. |

## 3. Class Methods
### Method: setElectronCount
*   **Method Type:** `public`
*   **Parameters:** `int count` (number of electrons).
*   **What the method does:** Updates the number of electrons in the cell and issues a redraw command (`invalidate()`).

### Method: onDraw
*   **Method Type:** `protected`
*   **What the method does:**
    1.  Draws a black square (the cell border).
    2.  If `electronCount >= 1`, draws the left arrow pointing up.
    3.  If `electronCount == 2`, draws the right arrow pointing down.
*   **When called:** When the cell is displayed in the list.

### Method: drawArrow
*   **Method Type:** `private`
*   **What the method does:** A helper function that draws a line with an arrowhead at the end based on given coordinates.

## 5. Interface Interaction (UI)
The component is a visual building block used to construct the orbital table.

## 7. General Logic of the Class
The class is very simple: it just receives a number (0, 1, or 2) and, depending on it, draws the corresponding number of arrows inside a square. This is a visual representation of the Pauli exclusion principle (no more than 2 electrons can be in one cell).

## 8. Simplified Explanation
**Explanation in simple words:**
`OrbitalCellView` is like a small box. It can hold two magic wands (electrons). The first wand is always placed with the tip up, and the second one with the tip down. If the box is empty, we just see an empty square.
