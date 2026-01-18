package com.employeemanagement;

import java.io.*;
import java.util.Scanner;

/**
 * Employee Management System - Console Application
 * Features: Add, View, Update, Delete employees
 * Storage: Arrays with file persistence
 */
public class EmployeeManagementSystem {
    private static final int MAX_EMPLOYEES = 100;
    private static final String DATA_FILE = "employees.dat";
    private Employee[] employees;
    private int employeeCount;
    private Scanner scanner;

    public EmployeeManagementSystem() {
        employees = new Employee[MAX_EMPLOYEES];
        employeeCount = 0;
        scanner = new Scanner(System.in);
        loadEmployeesFromFile();
    }

    /**
     * Main method - Entry point of the application
     */
    public static void main(String[] args) {
        EmployeeManagementSystem system = new EmployeeManagementSystem();
        
        // Handle command-line arguments if provided
        if (args.length > 0) {
            system.handleCommandLineArgs(args);
        } else {
            system.showMenu();
        }
    }

    /**
     * Handle command-line arguments
     */
    private void handleCommandLineArgs(String[] args) {
        String command = args[0].toLowerCase();
        
        switch (command) {
            case "add":
                if (args.length >= 8) {
                    try {
                        addEmployeeFromArgs(args);
                    } catch (Exception e) {
                        System.out.println("Error: Invalid arguments for add command.");
                        System.out.println("Usage: java EmployeeManagementSystem add <id> <name> <department> <number> <gender> <email> <salary>");
                    }
                } else {
                    System.out.println("Usage: java EmployeeManagementSystem add <id> <name> <department> <number> <gender> <email> <salary>");
                }
                break;
            case "view":
                viewAllEmployees();
                break;
            case "viewid":
                if (args.length >= 2) {
                    try {
                        int id = Integer.parseInt(args[1]);
                        viewEmployeeById(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Invalid employee ID.");
                    }
                } else {
                    System.out.println("Usage: java EmployeeManagementSystem viewid <employee_id>");
                }
                break;
            case "delete":
                if (args.length >= 2) {
                    try {
                        int id = Integer.parseInt(args[1]);
                        deleteEmployee(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Invalid employee ID.");
                    }
                } else {
                    System.out.println("Usage: java EmployeeManagementSystem delete <employee_id>");
                }
                break;
            default:
                System.out.println("Unknown command: " + command);
                System.out.println("Available commands: add, view, viewid, delete");
                showMenu();
        }
    }

    /**
     * Add employee from command-line arguments
     */
    private void addEmployeeFromArgs(String[] args) {
        int id = Integer.parseInt(args[1]);
        String name = args[2];
        String department = args[3];
        String number = args[4];
        String gender = args[5];
        String email = args[6];
        double salary = Double.parseDouble(args[7]);
        
        Employee emp = new Employee(id, name, department, number, gender, email, salary);
        if (addEmployee(emp)) {
            System.out.println("Employee added successfully!");
            saveEmployeesToFile();
        } else {
            System.out.println("Failed to add employee. ID might already exist or array is full.");
        }
    }

    /**
     * Display main menu
     */
    public void showMenu() {
        int choice;
        do {
            System.out.println("\n========== Employee Management System ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Employee by ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                
                switch (choice) {
                    case 1:
                        addEmployeeInteractive();
                        break;
                    case 2:
                        viewAllEmployees();
                        break;
                    case 3:
                        viewEmployeeByIdInteractive();
                        break;
                    case 4:
                        updateEmployee();
                        break;
                    case 5:
                        deleteEmployeeInteractive();
                        break;
                    case 6:
                        System.out.println("Thank you for using Employee Management System!");
                        saveEmployeesToFile();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // clear invalid input
                choice = 0;
            }
        } while (true);
    }

    /**
     * Add employee interactively
     */
    private void addEmployeeInteractive() {
        if (employeeCount >= MAX_EMPLOYEES) {
            System.out.println("Maximum employee limit reached!");
            return;
        }

        System.out.println("\n--- Add New Employee ---");
        
        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        // Check if ID already exists
        if (findEmployeeById(id) != null) {
            System.out.println("Employee with ID " + id + " already exists!");
            return;
        }
        
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String number = scanner.nextLine();
        
        System.out.print("Enter Gender (M/F/Other): ");
        String gender = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        
        Employee emp = new Employee(id, name, department, number, gender, email, salary);
        if (addEmployee(emp)) {
            System.out.println("Employee added successfully!");
            saveEmployeesToFile();
        }
    }

    /**
     * Add employee to array
     */
    private boolean addEmployee(Employee emp) {
        if (employeeCount >= MAX_EMPLOYEES) {
            return false;
        }
        
        if (findEmployeeById(emp.getEmployeeId()) != null) {
            return false;
        }
        
        employees[employeeCount] = emp;
        employeeCount++;
        return true;
    }

    /**
     * View all employees
     */
    private void viewAllEmployees() {
        if (employeeCount == 0) {
            System.out.println("\nNo employees found!");
            return;
        }
        
        System.out.println("\n--- All Employees ---");
        System.out.println("Total Employees: " + employeeCount);
        System.out.println("----------------------------------------");
        for (int i = 0; i < employeeCount; i++) {
            System.out.println(employees[i]);
            System.out.println("----------------------------------------");
        }
    }

    /**
     * View employee by ID (interactive)
     */
    private void viewEmployeeByIdInteractive() {
        System.out.print("\nEnter Employee ID to view: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine();
            viewEmployeeById(id);
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
        }
    }

    /**
     * View employee by ID
     */
    private void viewEmployeeById(int id) {
        Employee emp = findEmployeeById(id);
        if (emp != null) {
            System.out.println("\n--- Employee Details ---");
            System.out.println(emp);
        } else {
            System.out.println("Employee with ID " + id + " not found!");
        }
    }

    /**
     * Update employee
     */
    private void updateEmployee() {
        System.out.print("\nEnter Employee ID to update: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine();
            
            Employee emp = findEmployeeById(id);
            if (emp == null) {
                System.out.println("Employee with ID " + id + " not found!");
                return;
            }
            
            System.out.println("\nCurrent Employee Details:");
            System.out.println(emp);
            System.out.println("\n--- Update Employee Information ---");
            System.out.println("(Press Enter to keep current value)");
            
            System.out.print("Enter Employee Name [" + emp.getEmployeeName() + "]: ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) {
                emp.setEmployeeName(name);
            }
            
            System.out.print("Enter Department [" + emp.getDepartment() + "]: ");
            String department = scanner.nextLine();
            if (!department.isEmpty()) {
                emp.setDepartment(department);
            }
            
            System.out.print("Enter Phone Number [" + emp.getNumber() + "]: ");
            String number = scanner.nextLine();
            if (!number.isEmpty()) {
                emp.setNumber(number);
            }
            
            System.out.print("Enter Gender [" + emp.getGender() + "]: ");
            String gender = scanner.nextLine();
            if (!gender.isEmpty()) {
                emp.setGender(gender);
            }
            
            System.out.print("Enter Email [" + emp.getEmail() + "]: ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) {
                emp.setEmail(email);
            }
            
            System.out.print("Enter Salary [" + emp.getSalary() + "]: ");
            String salaryStr = scanner.nextLine();
            if (!salaryStr.isEmpty()) {
                try {
                    double salary = Double.parseDouble(salaryStr);
                    emp.setSalary(salary);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid salary format. Keeping current value.");
                }
            }
            
            System.out.println("Employee updated successfully!");
            saveEmployeesToFile();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
        }
    }

    /**
     * Delete employee (interactive)
     */
    private void deleteEmployeeInteractive() {
        System.out.print("\nEnter Employee ID to delete: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine();
            deleteEmployee(id);
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
        }
    }

    /**
     * Delete employee by ID
     */
    private void deleteEmployee(int id) {
        int index = -1;
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployeeId() == id) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Employee with ID " + id + " not found!");
            return;
        }
        
        // Shift elements to left
        for (int i = index; i < employeeCount - 1; i++) {
            employees[i] = employees[i + 1];
        }
        employees[employeeCount - 1] = null;
        employeeCount--;
        
        System.out.println("Employee with ID " + id + " deleted successfully!");
        saveEmployeesToFile();
    }

    /**
     * Find employee by ID
     */
    private Employee findEmployeeById(int id) {
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployeeId() == id) {
                return employees[i];
            }
        }
        return null;
    }

    /**
     * Save employees to file
     */
    private void saveEmployeesToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            for (int i = 0; i < employeeCount; i++) {
                writer.println(employees[i].toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving employees to file: " + e.getMessage());
        }
    }

    /**
     * Load employees from file
     */
    private void loadEmployeesFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null && employeeCount < MAX_EMPLOYEES) {
                Employee emp = Employee.fromFileString(line);
                if (emp != null) {
                    employees[employeeCount] = emp;
                    employeeCount++;
                }
            }
            System.out.println("Loaded " + employeeCount + " employee(s) from file.");
        } catch (IOException e) {
            System.out.println("Error loading employees from file: " + e.getMessage());
        }
    }
}

