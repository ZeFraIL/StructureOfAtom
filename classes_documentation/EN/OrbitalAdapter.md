# OrbitalAdapter Class Description

## 1. General Information
*   **Class Name:** `OrbitalAdapter`
*   **Type:** Adapter (RecyclerView Adapter)
*   **Purpose:** This class is responsible for displaying the list of quantum cells. Its main feature is that it implements **Hund's Rule**: electrons first occupy orbitals singly (with the same spin) before they start to pair up.
*   **Interaction:** Used in `QuantumCellsActivity` to visualize the electron configuration.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `orbitalCells` | `List<OrbitalCell>` | List of cell objects for rendering | In adapter methods to link data to the screen. |

## 3. Class Methods
### Method: prepareOrbitalCells
*   **Method Type:** `private`
*   **What the method does:**
    1.  Iterates through the entire electron configuration (1s, 2s, 2p...).
    2.  For each subshell, it determines the number of orbitals (1 for s, 3 for p, etc.).
    3.  Distributes electrons across cells according to Hund's Rule.
    4.  Creates a list of `OrbitalCell` objects that will later be drawn.
*   **When called:** Immediately upon creating the adapter.

### Method: getNumOrbitals
*   **Method Type:** `private`
*   **Return Value:** `int` (number of orbitals)
*   **What the method does:** Returns the number of "seating places" for a subshell type. 1 for s, 3 for p, 5 for d, 7 for f.

## 5. Interface Interaction (UI)
*   **item_orbital_cell.xml:** The layout for a single cell (contains an `OrbitalCellView` for drawing arrows and a `TextView` for the subshell name).

## 7. General Logic of the Class
The adapter receives a scientific notation (e.g., 2p^3), understands that these are 3 orbitals and 3 electrons, and creates 3 cells, each with one upward arrow.

## 8. Simplified Explanation
**Explanation in simple words:**
`OrbitalAdapter` is like a parking organizer. It knows that in zone "s" there is only 1 spot, and in zone "p" there are 3 spots. When cars (electrons) arrive, it parks them so that all empty spots are filled first, and only if no spots are left does it park cars in a second row.
