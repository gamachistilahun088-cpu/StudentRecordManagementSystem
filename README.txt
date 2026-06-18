Student Record Management System

This project is a Java OOP program that manages student records using File I/O.

The system has one Student class with:
- Student ID
- Name
- Department
- GPA

The program can:
- Add student
- Search student by ID
- Update student information
- Delete student
- Display all students
- Generate report

The report shows:
- Total students
- Highest GPA
- Lowest GPA
- Average GPA

File handling used:
- Text file using Scanner and PrintWriter
- Binary file using DataInputStream and DataOutputStream
- Object serialization using ObjectInputStream and ObjectOutputStream

The File class is used to:
- Create folder and files automatically
- Display file name, path, size, and last modified date

BufferedInputStream and BufferedOutputStream are used to create a backup file.

Exception handling is used to catch errors and stop the program from crashing.