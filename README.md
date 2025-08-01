# Advanced Calculator - Java Swing 🧮

A feature-rich, user-friendly scientific calculator built using **Java Swing** and the **exp4j** expression library. This calculator supports basic arithmetic, advanced mathematical functions (sin, cos, tan, sqrt, log, etc.), and expression history tracking — all packed in a well-designed and intuitive GUI.

---

## 🚀 Features

- ✅ Basic arithmetic: `+`, `-`, `*`, `/`
- ✅ Scientific functions: `sin`, `cos`, `tan`, `log`, `sqrt`, `^` (power)
- ✅ Expression parser using [`exp4j`](https://www.objecthunter.net/exp4j/)
- ✅ Backspace (`✖`) button for quick correction
- ✅ Expression validation with error handling
- ✅ History panel to view past calculations
- ✅ Clean and responsive Java Swing GUI

---

## 🖥️ User Interface Overview

### Main Interface
A sleek and responsive layout with number pad, scientific function buttons, and input display field.

### Expression Evaluation
Handles complex expressions like `cos(0) + 2 + sin(90)` and returns accurate results using exp4j parsing.

### Project Structure in Eclipse
Organized package structure with separation of GUI, logic, and utility classes for better maintainability.

---

## 🛠️ Technologies Used

- **Java 22**
- **Java Swing** for GUI
- **exp4j** for expression parsing
- **Eclipse IDE**
- **Git + GitHub**

---

## 📁 Project Structure

Advanced_Calculator/
│
├── src/
│ ├── com.shivansh.calculator.app/
│ │ └── CalculatorGUI.java
│ ├── com.shivansh.calculator.engine/
│ │ └── CalculatorEngine.java
│ ├── com.shivansh.calculator.history/
│ │ └── HistoryManager.java
│ └── com.shivansh.calculator.utils/
│ └── ExpressionValidator.java
│
├── lib/
│ └── exp4j-0.4.8.jar
└── README.md

🎯 Future Enhancements
Add dark mode toggle

Implement keyboard input support

Add graphing capability for equations

Multi-line expression view

Save/export calculation history

🤝 Contribution
Contributions are welcome! If you find bugs or want to improve the design, feel free to fork and submit a pull request.

📜 License
This project is licensed under the MIT License.

🙌 Acknowledgments
Special thanks to exp4j for providing a lightweight and fast expression parser.


