# 🧑‍💻 People Management System (Java OOP Console Application)

## 🎯 Objective
A mini console-based **People Management System** demonstrating advanced **Object-Oriented Programming (OOP)** concepts in Java — including abstraction, inheritance, interfaces, polymorphism, recursion, file I/O, and exception handling.

---

## 🧩 Features

- Abstract base class **Person** with common attributes and methods
- Subclasses:
    - **Student** – includes program, year, and GPA
    - **Professor** – includes department and title
    - **TeachingAssistant** – extends `Student` with assigned course
- **Interface `Evaluable`** for performance evaluation behavior
- **ArrayList<Person>** to manage all people dynamically
- **Menu-driven console interface** for:
    1. Add Person (Student, Professor, TA)
    2. List all People
    3. Search Person by ID or Name
    4. Remove Person by ID
    5. Celebrate Birthday (increments age)
    6. Show Performance Evaluation
    7. Run Countdown (recursion demo)
    8. Save & Exit
- **File I/O** for persistence — saves and loads from `people.txt`
- **Recursion methods:**
    - `factorial(int n)`
    - `countdown(int n)`
- **Exception Handling & Input Validation:**
    - Ensures age > 0 and GPA between 0.0 – 4.0
    - Gracefully handles invalid menu choices or input types

---

## 🗂️ Project Structure

