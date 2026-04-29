# Lab Assignment 8 — Composite Design Pattern
## New Era University Organizational Structure

---

## UML Class Diagram

![UML Class Diagram - Composite Design Pattern](uml_class_diagram.png)

---

## Design Pattern Roles

| Role | Class | Description |
|------|-------|-------------|
| **Component** | `EducationalUnit` | Interface declaring common operations for all objects in the composition |
| **Leaf** | `Teacher` | Individual entity with no children (budget = salary, students = 0) |
| **Leaf** | `Student` | Individual entity with no children (budget = −tuition, students = 1) |
| **Composite** | `Department` | Contains Teachers and Students; delegates operations recursively |
| **Composite** | `College` | Contains Departments, Teachers, Students, and sub-Colleges; delegates operations recursively |

---

## Hierarchy Example

```
New Era University (College - top-level)
├── College of Engineering
│   ├── Dept. of Computer Science
│   │   ├── Teacher: Prof. Juan Dela Cruz
│   │   ├── Teacher: Prof. Maria Santos
│   │   ├── Student: Alice Reyes
│   │   ├── Student: Bob Garcia
│   │   └── Student: Charlie Lim
│   ├── Dept. of Information Technology
│   │   ├── Teacher: Prof. Jose Rizal
│   │   ├── Teacher: Prof. Andres Bonifacio
│   │   ├── Student: Diana Cruz
│   │   └── Student: Edward Tan
│   └── College of Computing (sub-college)
│       └── Dept. of Cybersecurity
│           ├── Teacher: Prof. Gabriela Silang
│           ├── Student: Ivan Ramos
│           └── Student: Julia Aquino
└── College of Business
    ├── Dept. of Accountancy
    │   ├── Teacher: Prof. Emilio Aguinaldo
    │   ├── Student: Faye Mendoza
    │   └── Student: George Villanueva
    └── Dept. of Marketing
        ├── Teacher: Prof. Apolinario Mabini
        └── Student: Hannah Bautista
```

---

## Budget Calculation Logic

| Unit Type | Budget Formula |
|-----------|---------------|
| **Teacher** | `+salary` |
| **Student** | `−tuitionFee` |
| **Department** | `Σ(teacher salaries) − Σ(student tuition fees)` |
| **College** | `Σ(budgets of all sub-units)` |

> **Note:** A negative total budget means the unit collects more in tuition than it pays in salaries — this is expected behavior per the requirements.

---

## How to Run

```bash
# Compile all Java files
javac EducationalUnit.java Teacher.java Student.java Department.java College.java Main.java

# Run the client program
java Main
```

---

## Files

| File | Description |
|------|-------------|
| `EducationalUnit.java` | Component interface |
| `Teacher.java` | Leaf — teacher entity |
| `Student.java` | Leaf — student entity |
| `Department.java` | Composite — department container |
| `College.java` | Composite — college container |
| `Main.java` | Client program demonstrating the system |
