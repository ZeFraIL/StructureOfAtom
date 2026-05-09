# ElementAdapter Class Description

## 1. General Information
*   **Class Name:** `ElementAdapter`
*   **Type:** Adapter (RecyclerView Adapter)
*   **Purpose:** This class is responsible for linking the element data list to how it appears on the screen. It takes each `Element` object and "inserts" its data into an individual list item (row).
*   **Interaction:** Works inside `MainActionActivity`, uses the `item_element` layout, and notifies the application when an item is clicked via the `OnElementClickListener` interface.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `elements` | `List<Element>` | List of all chemical elements | In all adapter methods to retrieve data by position. |
| `listener` | `OnElementClickListener` | Object that "listens" for clicks | In the `bind` method to handle the click. |

## 3. Class Methods
### Method: onCreateViewHolder
*   **Method Type:** `public`
*   **Return Value:** `ElementViewHolder`
*   **What the method does:** Creates a new empty list item. It "inflates" the `item_element` XML layout file, turning it into a Java object.
*   **When called:** Automatically by the system when new cells need to be created on the screen.

### Method: onBindViewHolder
*   **Method Type:** `public`
*   **What the method does:** Takes the data of a specific element (e.g., Hydrogen) and passes it to the created cell.
*   **When called:** When the list is scrolled and a new cell needs to display data.

### Method: getItemCount
*   **Method Type:** `public`
*   **Return Value:** `int` (number of items)
*   **What the method does:** Tells the list how many total items need to be displayed.

## 5. Interface Interaction (UI)
*   **item_element.xml:** The layout for a single list row (contains text fields for the symbol and name).
*   **ViewHolder:** A special inner class that "holds" references to text fields so they don't have to be searched for every time.

## 7. General Logic of the Class
 The adapter works like a conveyor belt: it receives "raw" data (the list of elements), creates "packaging" for them (list cells), and fills each package with information. If a user clicks on a package, the adapter passes the signal back to the Activity.

## 8. Simplified Explanation
**Explanation in simple words:**
`ElementAdapter` is like a waiter in a restaurant. The menu (element list) is in the kitchen (`ElementData`), and you are the app screen. The waiter takes a dish, puts it on a plate (`ViewHolder`), and brings it to you. If you click on the dish, the waiter immediately informs the manager (`Activity`).
