# ElementData Class Description

## 1. General Information
*   **Class Name:** `ElementData`
*   **Type:** Normal Class (Singleton / Data Storage)
*   **Purpose:** This class serves as the application's local database. It stores information about chemical elements: their atomic numbers, symbols, names, and atomic masses.
*   **Interaction:** Provides data for `MainActionActivity` (for the list) and all visualization screens (to get properties of a specific element).

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `instance` | `ElementData` (static final) | The single instance of this class (Singleton pattern implementation) | In the `getInstance()` method. |
| `elements` | `Map<Integer, Element>` | A dictionary where the key is the atomic number and the value is the element data object | In all data retrieval methods. |

*   **instance:** Ensures that only one copy of the element database exists in the application, saving memory.
*   **elements:** The main "table" of data.

## 3. Class Methods
### Method: getInstance
*   **Method Type:** `public static`
*   **Return Value:** `ElementData` (object of the current class)
*   **What the method does:** Allows other classes to access the element database without creating a new object (via `ElementData.getInstance()`).
*   **When called:** Every time element data needs to be read.

### Method: getElement
*   **Method Type:** `public`
*   **Return Value:** `Element` (nested class object with data)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `atomicNumber` | `int` | Atomic number of the element to find. |
*   **What the method does:** Searches the dictionary for an element by its number and returns it.

### Method: getAllElements
*   **Method Type:** `public`
*   **Return Value:** `List<Element>` (list of all elements)
*   **What the method does:** Returns a complete list of all elements available in the app to display in the main menu.

## 7. General Logic of the Class
Upon the first call to the class, an object is created and immediately populated with data for the first 20 elements of the periodic table (from Hydrogen to Calcium). After that, the class simply "provides" this data upon request from other parts of the program.

## 8. Simplified Explanation
**Explanation in simple words:**
`ElementData` is like an electronic encyclopedia or a reference book that sits on a shelf in a single copy. If another class (e.g., a visualization screen) wants to know Oxygen's mass, it goes to this reference book, opens the correct page, and reads the information.
