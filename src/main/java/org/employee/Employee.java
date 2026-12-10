package org.employee;

import org.payable.Payable;

public abstract class Employee implements Payable {

    private final int id;
    private String name;
    private String dept;

    public Employee(int id, String name, String dept) throws InvalidEmployeeException {
        if (id <= 0) {
            throw new InvalidEmployeeException("Employee ID must be a positive number.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidEmployeeException("Employee name must not be blank.");
        }
        if (dept == null || dept.trim().isEmpty()) {
            throw new InvalidEmployeeException("Department must not be blank.");
        }
        this.id = id;
        this.name = name.trim();
        this.dept = dept.trim();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public void displayDetails() {
        System.out.println("ID         : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + dept);
    }
}
