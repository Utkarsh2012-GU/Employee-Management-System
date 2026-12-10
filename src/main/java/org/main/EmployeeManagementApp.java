package org.main;

import java.util.Scanner;

import org.employee.ContractEmployee;
import org.employee.Employee;
import org.employee.FullTimeEmployee;
import org.employee.InvalidEmployeeException;

public class EmployeeManagementApp {

    private static final int CAPACITY = 5;
    private static final Employee[] employees = new Employee[CAPACITY];
    private static int count = 0;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 7) {
            printMenu();
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice! Please enter a number from 1 to 7.\n");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    addFullTimeEmployee();
                    break;
                case 2:
                    addContractEmployee();
                    break;
                case 3:
                    viewAllEmployees();
                    break;
                case 4:
                    searchEmployee();
                    break;
                case 5:
                    calculatePay();
                    break;
                case 6:
                    System.out.println("Total employees added: " + count + " (capacity " + CAPACITY + ")");
                    break;
                case 7:
                    System.out.println("Thank you. Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number from 1 to 7.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Full-Time Employee");
        System.out.println("2. Add Contract Employee");
        System.out.println("3. View All Employees");
        System.out.println("4. Search Employee by ID");
        System.out.println("5. Calculate Employee Monthly Pay");
        System.out.println("6. Display Total Employee Count");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    // ---------- operations ----------

    private static void addFullTimeEmployee() {
        try {
            checkCapacity();
            int id = readInt("Enter Employee ID: ");
            checkDuplicate(id);
            String name = readString("Enter Name: ");
            String dept = readString("Enter Department: ");
            double basic = readDouble("Enter Basic Salary: ");
            double hra = readDouble("Enter HRA percentage (0-100): ");
            double allowance = readDouble("Enter Other Allowance: ");

            Employee emp = new FullTimeEmployee(id, name, dept, basic, hra, allowance);
            employees[count++] = emp;   // store only after validation succeeds
            System.out.println("Full-Time Employee added successfully.");
        } catch (InvalidEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addContractEmployee() {
        try {
            checkCapacity();
            int id = readInt("Enter Employee ID: ");
            checkDuplicate(id);
            String name = readString("Enter Name: ");
            String dept = readString("Enter Department: ");
            double rate = readDouble("Enter Daily Rate: ");
            int days = readInt("Enter Payable Days (0-31): ");

            Employee emp = new ContractEmployee(id, name, dept, rate, days);
            employees[count++] = emp;   // store only after validation succeeds
            System.out.println("Contract Employee added successfully.");
        } catch (InvalidEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllEmployees() {
        if (count == 0) {
            System.out.println("No employees to display.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("---------------- Employee " + (i + 1) + " ----------------");
            employees[i].displayDetails();
        }
    }

    private static void searchEmployee() {
        try {
            int id = readInt("Enter Employee ID to search: ");
            Employee e = findById(id);
            if (e == null) {
                System.out.println("Employee with ID " + id + " not found.");
            } else {
                e.displayDetails();
            }
        } catch (InvalidEmployeeException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void calculatePay() {
        try {
            int id = readInt("Enter Employee ID: ");
            Employee e = findById(id);
            if (e == null) {
                System.out.println("Employee with ID " + id + " not found.");
            } else {
                // Runtime polymorphism: the overridden version for the actual type runs
                System.out.printf("Monthly pay for %s (ID %d): %.2f%n",
                        e.getName(), e.getId(), e.calculateMonthlyPay());
            }
        } catch (InvalidEmployeeException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    private static Employee findById(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getId() == id) {
                return employees[i];
            }
        }
        return null;
    }

    private static void checkCapacity() throws InvalidEmployeeException {
        if (count >= CAPACITY) {
            throw new InvalidEmployeeException("Employee capacity is full (" + CAPACITY + ").");
        }
    }

    private static void checkDuplicate(int id) throws InvalidEmployeeException {
        if (findById(id) != null) {
            throw new InvalidEmployeeException("Employee ID " + id + " already exists.");
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    private static int readInt(String prompt) throws InvalidEmployeeException {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidEmployeeException("Please enter a valid whole number.");
        }
    }

    private static double readDouble(String prompt) throws InvalidEmployeeException {
        System.out.print(prompt);
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidEmployeeException("Please enter a valid number.");
        }
    }
}
