# Student / College Management System (Java Swing Mini Project)

A desktop GUI application built with **Java Swing** for managing student records —
add, edit, delete, and search students, with data saved to a local file so it
persists between runs. No database setup required.

## Features
- Login screen (demo credentials: `admin` / `admin123`)
- Dashboard with a live table of all students
- Add / Edit / Delete student records
- Search by ID, Name, or Course
- Data automatically saved to `data/students.csv` (created on first run)
- Input validation (required fields, year must be 1–4, no duplicate IDs)

## Project Structure
```
StudentManagementSystem/
├── src/com/college/sms/
│   ├── Main.java            (entry point)
│   ├── LoginForm.java        (login screen)
│   ├── DashboardFrame.java   (main window with table + buttons)
│   ├── StudentDialog.java    (add/edit popup form)
│   ├── Student.java          (data model)
│   └── StudentDAO.java       (file read/write logic)
├── data/                     (auto-created; stores students.csv)
└── README.md
```

## How to Run

### Option A — IntelliJ IDEA / Eclipse / NetBeans (recommended for submission)
1. Open the `StudentManagementSystem` folder as a project (or import `src` as source root).
2. Make sure `src` is marked as the **Sources Root**.
3. Run `Main.java` (right-click → Run).

### Option B — Command line
From inside the `StudentManagementSystem` folder:

```bash
# Compile
javac -d out src/com/college/sms/*.java

# Run (make sure you run it from this folder so the data/ folder is created here)
java -cp out com.college.sms.Main
```

On Windows, use `\` instead of `/` if needed, but the same commands work in
PowerShell/CMD too since forward slashes are generally accepted by `javac`/`java`.

## Notes for your submission / viva
- Data storage: uses **file I/O (CSV text file)** instead of JDBC/MySQL, so it
  runs anywhere with zero setup. If your teacher wants a database version instead,
  this can be swapped for JDBC with a few changes to `StudentDAO.java` — happy to
  extend it if you need that.
- Login is hard-coded for demo purposes; a real system would hash passwords and
  store users in a database.
- The GUI is built with core Swing components (`JFrame`, `JTable`, `JDialog`,
  `JOptionPane`) — no external libraries needed.

## Possible Extensions (good for "future scope" in your report)
- Multiple user roles (admin / faculty / student)
- Export records to PDF or Excel
- Attendance and grades modules
- Switch storage to MySQL via JDBC
