package com.java8.Entity;

public class Employee {
    private int employeeId;
    private String employeeName;
    private String employeeDept;
    private double employeeSalary;


    public Employee() {
    }

    public Employee(int employeeId, String employeeName, String employeeDept, double employeeSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeDept = employeeDept;
        this.employeeSalary = employeeSalary;
    }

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

    public String getEmployeeDept() {
        return employeeDept;
    }

    public void setEmployeeDept(String employeeDept) {
        this.employeeDept = employeeDept;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    @Override
    public String toString() {
        return "Employee ID: " + employeeId +" | Employee Name: " + employeeName + " | Employee Department: " + employeeDept + " | Employee Salary: " + employeeSalary;
    }
}
