# AtomVisualizerActivity Class Description

## 1. General Information
*   **Class Name:** `AtomVisualizerActivity`
*   **Type:** Activity (Visualization Screen)
*   **Purpose:** This screen is responsible for displaying an animated planetary model of the atom. Here, the user sees the nucleus (protons and neutrons) and electrons moving around it.
*   **Interaction:** Receives the atomic number of the element from `MainActionActivity` and passes it to the specialized graphic component `AtomView`.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `EXTRA_ATOMIC_NUMBER` | `String` (static final) | Key label for receiving data from another screen | In receiving the `Intent` and in `MainActionActivity` for sending. |

*   **EXTRA_ATOMIC_NUMBER:** This is the "mailbox name" through which the previous screen passes the number of the selected element.

## 3. Class Methods
### Method: onCreate
*   **Method Type:** `protected`
*   **Return Value:** `void`
*   **What the method does:**
    1.  Loads the `activity_atom_visualizer` layout.
    2.  Finds the graphic component `AtomView` and the mode toggle button.
    3.  Extracts the atomic number from the `Intent`.
    4.  If the number is received, it informs the `atomView` component so it can start drawing the correct atom.
    5.  Sets the screen title (the name of the element).
    6.  Configures the `toggleTransitionsButton` to show/hide electron transition arrows.
*   **When called:** When the "Model" mode is selected in the main menu.

## 4. Lifecycle (Activity)
*   **onCreate():** Graphics initialization and receiving atom data.

## 5. Interface Interaction (UI)
*   **AtomView:** A custom component (a kind of "canvas") on which the atom is drawn.
*   **Button:** A button to enable the energy transition demonstration mode.

## 6. Interaction with other components
*   **Intent:** Accepts data (atomic number).
*   **ElementData:** Used to get the element's name by its number.

## 7. General Logic of the Class
The class acts as a mediator: it takes the element number sent by the previous screen, finds the element's name based on that number, and issues a "draw" command to the `AtomView` component. It also listens for button clicks to change the drawing mode.

## 8. Simplified Explanation
**Explanation in simple words:**
`AtomVisualizerActivity` is like a projector in a classroom. The previous screen (the teacher) says: "Show us a Lithium atom!". This class sets up the projector (`AtomView`), puts a "Lithium" sign on the screen, and starts the animation so students can see how the electrons move.
