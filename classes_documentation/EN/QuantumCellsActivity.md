# QuantumCellsActivity Class Description

## 1. General Information
*   **Class Name:** `QuantumCellsActivity`
*   **Type:** Activity (Visualization Screen)
*   **Purpose:** This screen displays the distribution of electrons across quantum cells (orbitals). Each cell is a square where arrows show electrons with "up" and "down" spins.
*   **Interaction:** Receives the atomic number from `MainActionActivity`, requests the configuration calculation from `ElectronConfigurator`, and outputs the result via `OrbitalAdapter`.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `EXTRA_ATOMIC_NUMBER` | `String` (static final) | Key for receiving data | In extracting the element number from the `Intent`. |

## 3. Class Methods
### Method: onCreate
*   **Method Type:** `protected`
*   **Return Value:** `void`
*   **What the method does:**
    1.  Loads the `activity_quantum_cells` layout.
    2.  Retrieves the atomic number from the `Intent`.
    3.  Sets the screen title with the element's name.
    4.  Calls `ElectronConfigurator.configure(atomicNumber)` to get subshell data (1s, 2s, etc.).
    5.  Configures a `RecyclerView` with a grid (`GridLayoutManager`) to display the cells.
    6.  Creates an `OrbitalAdapter`, which turns scientific data into visual squares.
*   **When called:** When the "Cells" mode is selected in the menu.

## 4. Lifecycle (Activity)
*   **onCreate():** Data preparation and orbital table setup.

## 5. Interface Interaction (UI)
*   **RecyclerView:** The main grid for displaying quantum cells. Uses `GridLayoutManager` to arrange elements in multiple columns.

## 6. Interaction with other components
*   **ElectronConfigurator:** Used to calculate how many electrons are in each subshell.
*   **OrbitalAdapter:** The link between calculations and visual elements.

## 7. General Logic of the Class
The class receives a number (e.g., 6 for Carbon), asks the configurator to find that electrons are in 1s, 2s, and 2p, and passes this information to the adapter, which draws the corresponding number of squares with arrows.

## 8. Simplified Explanation
**Explanation in simple words:**
`QuantumCellsActivity` is like a seating plan for a movie theater. Each orbital is a seat that can accommodate a maximum of two viewers (electrons). This class looks at how many "viewers" have arrived and seats them in rows (1s, 2s...), showing us the final hall layout.
