# EnergyLevelView Class Description

## 1. General Information
*   **Class Name:** `EnergyLevelView`
*   **Type:** Custom View (User Graphic Component)
*   **Purpose:** This class draws a scientific diagram of energy levels. It shows energy levels as horizontal lines and transition arrows between them.
*   **Interaction:** Used in `EnergyLevelActivity`.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `energyLevels` | `Map<Integer, Double>` | List of levels (n) and their energy values | In calculating line positions. |
| `linePaint`, `arrowPaint` | `Paint` | Settings for drawing lines and arrows | In the `onDraw` method. |

## 3. Class Methods
### Method: generateEnergyLevels
*   **Method Type:** `private`
*   **What the method does:** Calculates energy values for levels n=1, n=2, etc., using the hydrogen-like atom formula (E = -13.6 / n²). This is necessary so that lines on the screen are spaced at physically correct distances from each other.

### Method: onDraw
*   **Method Type:** `protected`
*   **What the method does:**
    1.  Draws horizontal lines for each energy level.
    2.  Labels each level (n=1, n=2...).
    3.  Draws colored transition arrows from upper levels to lower ones.
*   **When called:** When the screen is rendered.

## 5. Interface Interaction (UI)
The component independently renders all graphics on the provided Canvas.

## 7. General Logic of the Class
The class translates abstract physical quantities (energy in electron-volts) into pixels on the screen. The higher the energy level, the higher the line is drawn. It then connects these lines with arrows, showing how an electron can lose energy by emitting a quantum of light.

## 8. Simplified Explanation
**Explanation in simple words:**
`EnergyLevelView` is like a graph showing which "floors" an electron can live on. The higher the floor, the more energy is needed. Arrows show how an electron "jumps" down. This helps to visually understand complex quantum physics.
