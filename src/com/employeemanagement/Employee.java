package com.employeemanagement;

/**
 * Employee class to represent an employee with all required fields
 */
public class Employee {
    private int employeeId;
    private String employeeName;
    private String department;
    private String number;
    private String gender;
    private String email;
    private double salary;

    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(int employeeId, String employeeName, String department, 
                   String number, String gender, String email, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.number = number;
        this.gender = gender;
        this.email = email;
        this.salary = salary;
    }

    // Getters and Setters
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Method to convert employee to string for file storage
    public String toFileString() {
        return employeeId + "|" + employeeName + "|" + department + "|" + 
               number + "|" + gender + "|" + email + "|" + salary;
    }

    // Method to create employee from file string
    public static Employee fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 7) {
            return new Employee(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                parts[3],
                parts[4],
                parts[5],
                Double.parseDouble(parts[6])
            );
        }
        return null;
    }

    // Override toString for display
    @Override
    public String toString() {
        return String.format(
            "Employee ID: %d\nName: %s\nDepartment: %s\nPhone: %s\nGender: %s\nEmail: %s\nSalary: %.2f\n",
            employeeId, employeeName, department, number, gender, email, salary
        );
    }
}

