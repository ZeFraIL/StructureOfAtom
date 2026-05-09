# 📱 Android App Documentation "StructureOfAtom"

## 🧾 General Information
**Project Name:**  
StructureOfAtom

**Author(s):**  
Zeev Fraiman

**Date:**  
May 2024

**Language:**  
Java

**Development Environment:**  
Android Studio

**Android Version (minSdk / targetSdk):**  
28 / 36

---

## 🎯 Project Purpose
• **What task does the app solve:**  
It allows visualizing the structure of atoms of various chemical elements, calculating electron configurations, and displaying quantum cells and energy levels.

• **Why is this task important:**  
Understanding atomic structure is fundamental to chemistry and physics, but it is often difficult to visualize abstractly. The app makes learning visual and interactive.

• **Target Audience:**  
Students, teachers, and chemistry enthusiasts.

---

## 📌 Application Requirements
### Functional Requirements
• Display a list of chemical elements.  
• Calculate electron configuration based on the atomic number (Aufbau principle).  
• Visualize the planetary model of the atom.  
• Display quantum cells (orbitals).  
• Build an energy level diagram.

### Non-functional Requirements
• **Performance:** Fast rendering of custom graphic elements.  
• **Usability:** Intuitive interface with quick switching between visualization modes.  
• **Reliability:** Accurate electron distribution algorithms.

---

## 🧠 General Architecture
• **Approach:**  
MVC (Model-View-Controller) / Classic Activity-based Android architecture.

• **Why it was chosen:**  
For an educational app focusing on graphics and calculation logic, separating data (Model), custom views (View), and Activities (Controller) ensures code maintainability.

• **Main Components:**  
- **Model:** `ElementData` (element metadata), `ElectronConfigurator` (logic).  
- **View:** `AtomView`, `EnergyLevelView` (custom renderers).  
- **Controller:** `MainActivity`, `MainActionActivity`, `AtomVisualizerActivity`.

---

## 🧩 UML Diagram
`[MainActivity] -> [MainActionActivity]`  
`[MainActionActivity] -> [ElementData]`  
`[MainActionActivity] -> [AtomVisualizerActivity] -> [AtomView]`  
`[MainActionActivity] -> [QuantumCellsActivity] -> [OrbitalAdapter]`  
`[MainActionActivity] -> [EnergyLevelActivity] -> [EnergyLevelView]`  
`[ElectronConfigurator] used in all visualizers`

**Package Organization:**  
All classes are located in the main package `zeev.fraiman.structureofatom`. This simplifies navigation for a small project.

---

## 🧩 Detailed Class Description
### 📌 Class: MainActivity
**Role:**  
Splash Screen.  
**Responsibility:**  
Display the logo upon startup and transition to the main functionality.  
**Main Methods:**  
- `onCreate()` — sets a timer and starts `MainActionActivity`.

### 📌 Class: MainActionActivity
**Role:**  
Main menu and element list.  
**Responsibility:**  
User interaction for selecting a chemical element.  
**Main Methods:**  
- `onElementClick()` — opens a dialog for choosing the visualization type.

### 📌 Class: ElectronConfigurator
**Role:**  
Computational core.  
**Responsibility:**  
Calculates electron distribution across subshells (1s, 2s, 2p...).

---

## 🔄 App Workflow Diagram
1. User launches the app (Splash Screen).
2. Selects an element from the list in `MainActionActivity`.
3. In the dialog, chooses "Model", "Cells", or "Diagram".
4. The app calculates the configuration and opens the corresponding Activity.

---

## 🎨 UI/UX Analysis
• **Why the interface is designed this way:**  
Standard `RecyclerView` for lists ensures a familiar experience for Android users. Dialogs are used to keep the screen hierarchy flat.  
• **Principles:**  
- **Simplicity:** Minimum clicks to get results.  
- **Logic:** Button names match chemical terminology.  
- **Accessibility:** Large fonts and high-contrast colors.

---

## ⚙️ Threading
• **Used:** `Handler` for the Splash Screen delay.  
• **Why:** Simple and effective for short-lived tasks.  
• **Prevention:** Calculation logic in `ElectronConfigurator` is optimized and runs instantly without blocking the UI thread.

---

## 💾 Data Management
• **Storage:** In-memory via the `ElementData` singleton.  
• **Why:** Chemical element data is static and doesn't require an external database.  
• **Integrity:** Guaranteed by immutable hardcoded data.

---

## 🔐 Security
• The app does not collect personal data and works offline, ensuring maximum privacy.

---

## 🧪 Testing
• **Unit Tests:** Verifying `ElectronConfigurator` accuracy for various atomic numbers.  
• **UI Tests:** Verifying navigation between screens.

---

## 🐞 Error Handling
• Input validation for atomic numbers.  
• `try-catch` blocks where appropriate for data processing.

---

## ⚡ Performance
• Optimized custom drawing in `onDraw()` for smooth animations in `AtomView`.

---

## 🚀 Future Extensions
• Adding 3D atom models.  
• Periodic table grid view.  
• Isotope information.

---

## 📊 Project Self-Assessment
| Criterion | Score (1–10) |
| :--- | :--- |
| Architecture | 8 |
| Code | 9 |
| UI/UX | 8 |
| Reliability | 10 |
| **Overall Level** | **9** |

---

## 🏁 Conclusion
The project successfully visualizes atomic structure. The electron distribution algorithm and custom graphic components are the highlights. Developed deep expertise in Android custom views and Java algorithms.
