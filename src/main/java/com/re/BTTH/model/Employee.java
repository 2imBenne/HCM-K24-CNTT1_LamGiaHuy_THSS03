package com.re.BTTH.model;

public class Employee {
    private int id;
    private String fullName;
    private String department;
    private double salary;

    public Employee() {

    }

    public Employee(int id, String fullName, String departmant, double salary) {
        this.id = id;
        this.fullName = fullName;
        this.department = departmant;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String departmant) {
        this.department = departmant;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
