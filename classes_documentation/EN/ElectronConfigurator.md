# ElectronConfigurator Class Description

## 1. General Information
*   **Class Name:** `ElectronConfigurator`
*   **Type:** Normal Class (Utility/Logic)
*   **Purpose:** This class is the "brain" of the application. It calculates how electrons are distributed across atom orbitals according to the Aufbau principle (the rule of filling levels from lowest to highest energy).
*   **Interaction:** Used in all visualization screens (`MainActionActivity`, `AtomVisualizerActivity`, etc.) to get accurate data about the structure of a specific atom.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `AUFBAU_ORDER` | `String[]` (static final) | List of subshells in the order of their filling (1s, 2s, 2p...) | In the `configure` method to iterate through levels. |

*   **AUFBAU_ORDER:** An array of strings containing the scientific sequence of filling electron shells. This allows the program to follow the laws of chemistry.

## 3. Class Methods
### Method: getCapacity
*   **Method Type:** `private static`
*   **Return Value:** `int` (maximum number of electrons in a subshell)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `subshell` | `String` | Subshell name (e.g., "s", "p", "d", "f"). |
*   **What the method does:** Determines the capacity of a level. If it's "s"—2 electrons, "p"—6, "d"—10, "f"—14.
*   **When called:** Inside the `configure` method.

### Method: configure
*   **Method Type:** `public static`
*   **Return Value:** `Map<String, Integer>` (a dictionary where the key is the level name and the value is the number of electrons on it)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `atomicNumber` | `int` | Atomic number of the element (number of electrons). |
*   **What the method does:**
    1.  Creates an empty list for the configuration.
    2.  Takes the total number of electrons (equal to the atomic number).
    3.  Iterates through the `AUFBAU_ORDER` list.
    4.  For each shell, it checks: "Are there any electrons left?".
    5.  Fills the shell to its maximum or with the remaining electrons and moves to the next one.
*   **When called:** Whenever the electronic formula of an element needs to be determined.

## 5. Interface Interaction (UI)
*   This class has no visual interface. It works exclusively with numbers and logic.

## 7. General Logic of the Class
The class acts like an automatic distributor. You give it a number (e.g., 11 for Sodium), and it distributes those 11 electrons into "boxes": it puts 2 in 1s, 2 more in 2s, 6 in 2p, and the last electron goes to 3s.

## 8. Simplified Explanation
**Explanation in simple words:**
Imagine a multi-story hotel where each floor has different types of rooms. "s" is a small room for two, "p" is a larger one for six. The hotel rule is: you cannot check people into the second floor until the first floor is full. `ElectronConfigurator` is the hotel manager who takes a group of tourists (electrons) and settles them into rooms strictly according to the rules until there are no tourists left.
