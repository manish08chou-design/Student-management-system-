# Student Management System | Syntecxhub Java Internship

**Developer:** Manish Chouhan  
**Program:** Syntecxhub – Java Programming Internship  
**Project:** Student Management System  
**Level:** Beginner-friendly  
**Language:** Java

## Overview
A menu-driven, console-based Java application for managing student records. It demonstrates object-oriented programming, classes and objects, `ArrayList`, loops, methods, input validation, and CRUD operations.

## Features
- Add a student with an automatically assigned ID
- View all student records in a formatted table
- Search for a student by ID
- Update student details (press Enter to keep an existing value)
- Delete a student after confirmation
- Validate numeric input, age, required fields, and email format
- Handle empty records and unknown student IDs

## Technology
- Java (JDK 8 or later)
- `ArrayList` for in-memory record storage
- `Scanner` for console input

## Project structure
```text
Syntecxhub_Student_Management_System/
├── src/
│   └── StudentManagementSystem.java
├── docs/
│   └── Project_Report.pdf
├── sample/
│   └── sample_output.txt
├── README.md
├── LINKEDIN_POST.md
└── .gitignore
```

## Run the project
1. Install a JDK (Java 8 or later).
2. Open a terminal in the project folder.
3. Compile:
   ```bash
   javac -d out src/StudentManagementSystem.java
   ```
4. Run:
   ```bash
   java -cp out StudentManagementSystem
   ```

If your terminal is already inside `src`, you can also run `javac StudentManagementSystem.java` followed by `java StudentManagementSystem`.

## Menu
```text
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Exit
```

## Sample data
You can use the following example when trying the application:
- Name: Aanya Sharma
- Age: 20
- Course: BCA
- Email: aanya@example.com

See [`sample/sample_output.txt`](sample/sample_output.txt) for an illustrative console session.

## Important note about storage
This beginner version stores records in an `ArrayList` while the program is running. Records are cleared when the application exits. Database or file-based persistence can be added as a future enhancement.

## Learning outcomes
- Model real-world records with a Java class
- Create and use objects
- Perform CRUD operations with an `ArrayList`
- Break a program into reusable methods
- Validate and handle console input

## Future enhancements
- Save records to a file or database
- Add login and role-based access
- Add sorting and filtering
- Build a graphical user interface

## Internship brief
This project is based on Project 2 (Student Management System) in the Syntecxhub Java Programming internship task brief. The brief asks for a console-based student information system with add, view, update, delete, Java classes, `ArrayList` or file handling, input validation, menu navigation, and formatted output.

---
Created by **Manish Chouhan**.
