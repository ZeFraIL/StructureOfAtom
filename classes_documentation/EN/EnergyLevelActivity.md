# EnergyLevelActivity Class Description

## 1. General Information
*   **Class Name:** `EnergyLevelActivity`
*   **Type:** Activity (Visualization Screen)
*   **Purpose:** This screen displays the atom's energy level diagram. It shows the levels (n=1, n=2...) and possible electron transitions between them as colored arrows.
*   **Interaction:** Receives the atomic number from `MainActionActivity` and passes it to the custom graphic component `EnergyLevelView`.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `EXTRA_ATOMIC_NUMBER` | `String` (static final) | Label for passing the atomic number | In receiving data from the `Intent`. |

## 3. Class Methods
### Method: onCreate
*   **Method Type:** `protected`
*   **Return Value:** `void`
*   **What the method does:**
    1.  Loads the `activity_energy_level` layout.
    2.  Finds the `EnergyLevelView` component.
    3.  Extracts the atomic number from the `Intent`.
    4.  Passes the number to `energyLevelView.setAtomicNumber()`.
    5.  Sets the title "Energy Level Diagram" with the element's name.
*   **When called:** When the "Diagram" mode is selected in the menu.

## 4. Lifecycle (Activity)
*   **onCreate():** Screen initialization and starting the diagram drawing.

## 5. Interface Interaction (UI)
*   **EnergyLevelView:** A graphic area where level lines and transition arrows are drawn programmatically.

## 6. Interaction with other components
*   **ElementData:** Used to get the element's name.
*   **EnergyLevelView:** Receives drawing commands.

## 7. General Logic of the Class
The class serves as a container for a complex graphic component. Its main task is to ensure that the correct atomic number gets to the `EnergyLevelView` so that the diagram matches the selected element.

## 8. Simplified Explanation
**Explanation in simple words:**
`EnergyLevelActivity` is like a page in an atlas showing a ladder. Each step is an electron's energy level. This class simply opens the correct page of the atlas for a specific atom so you can see how electrons "jump" from one step to another.
