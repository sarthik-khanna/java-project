# Employee Management System

A Core Java console application for managing employee information. This is a command-line based application with no database, no UI, and no frameworks - just pure Java.

## Features

- ✅ Add new employees
- ✅ View all employees
- ✅ View employee by ID
- ✅ Update employee information
- ✅ Delete employees
- ✅ File-based persistence (local storage)
- ✅ Command-line argument support
- ✅ Interactive menu-driven interface

## Employee Fields

Each employee record contains:
- Employee ID
- Employee Name
- Department
- Phone Number
- Gender
- Email
- Salary

## Tech Stack

- **Java** (Core Java)
- **Switch-Case** statements for menu navigation
- **Command-line arguments** support
- **Arrays** for data storage
- **File I/O** for persistence
- **OOP concepts** (Classes, Objects, Encapsulation)

## Project Structure

```
java/
├── src/
│   └── com/
│       └── employeemanagement/
│           ├── Employee.java
│           └── EmployeeManagementSystem.java
├── employees.dat (auto-generated data file)
└── README.md
```

## How to Compile

1. Navigate to the project root directory (`java` folder)
2. Compile the Java files:

```bash
javac -d . src/com/employeemanagement/*.java
```

Or on Windows:
```cmd
javac -d . src\com\employeemanagement\*.java
```

## How to Run

### Interactive Mode (Menu-driven)

```bash
java com.employeemanagement.EmployeeManagementSystem
```

### Command-line Arguments Mode

**Add Employee:**
```bash
java com.employeemanagement.EmployeeManagementSystem add <id> <name> <department> <number> <gender> <email> <salary>
```

Example:
```bash
java com.employeemanagement.EmployeeManagementSystem add 101 "John Doe" "IT" "1234567890" "M" "john@example.com" 50000
```

**View All Employees:**
```bash
java com.employeemanagement.EmployeeManagementSystem view
```

**View Employee by ID:**
```bash
java com.employeemanagement.EmployeeManagementSystem viewid <employee_id>
```

Example:
```bash
java com.employeemanagement.EmployeeManagementSystem viewid 101
```

**Delete Employee:**
```bash
java com.employeemanagement.EmployeeManagementSystem delete <employee_id>
```

Example:
```bash
java com.employeemanagement.EmployeeManagementSystem delete 101
```

## Usage Instructions

### Interactive Menu

When you run the application without arguments, you'll see a menu:

```
========== Employee Management System ==========
1. Add Employee
2. View All Employees
3. View Employee by ID
4. Update Employee
5. Delete Employee
6. Exit
Enter your choice:
```

1. **Add Employee**: Enter all employee details (ID, Name, Department, Phone, Gender, Email, Salary)
2. **View All Employees**: Display all stored employees
3. **View Employee by ID**: Search and display a specific employee
4. **Update Employee**: Modify employee information (press Enter to keep current values)
5. **Delete Employee**: Remove an employee by ID
6. **Exit**: Save data and exit the application

## Data Storage

- Employee data is stored in `employees.dat` file in the project root
- Data is automatically saved after each add, update, or delete operation
- Data is automatically loaded when the application starts
- Maximum capacity: 100 employees (configurable in code)

## Notes

- Employee IDs must be unique
- All data is persisted to a local file (`employees.dat`)
- The application uses arrays for in-memory storage
- No external dependencies required - pure Java

## Example Workflow

1. Run the application: `java com.employeemanagement.EmployeeManagementSystem`
2. Choose option 1 to add an employee
3. Enter all required details
4. Choose option 2 to view all employees
5. Choose option 4 to update an employee
6. Choose option 5 to delete an employee
7. Choose option 6 to exit (data is automatically saved)

## Requirements

- Java JDK 8 or higher
- No external libraries required

