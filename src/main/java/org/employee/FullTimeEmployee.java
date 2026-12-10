package org.employee;

public class FullTimeEmployee extends Employee {

    private double basicSalary;
    private double hraPercent;
    private double otherAllowance;

    // Full constructor
    public FullTimeEmployee(int id, String name, String dept,
                            double basicSalary, double hraPercent, double otherAllowance)
            throws InvalidEmployeeException {
        super(id, name, dept);                       // constructor chaining to parent
        if (basicSalary < 0) {
            throw new InvalidEmployeeException("Basic salary must not be negative.");
        }
        if (hraPercent < 0 || hraPercent > 100) {
            throw new InvalidEmployeeException("HRA percentage must be between 0 and 100.");
        }
        if (otherAllowance < 0) {
            throw new InvalidEmployeeException("Other allowance must not be negative.");
        }
        this.basicSalary = basicSalary;
        this.hraPercent = hraPercent;
        this.otherAllowance = otherAllowance;
    }

    // Overloaded constructor: no allowance -> chains to the full constructor
    public FullTimeEmployee(int id, String name, String dept,
                            double basicSalary, double hraPercent)
            throws InvalidEmployeeException {
        this(id, name, dept, basicSalary, hraPercent, 0);
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getHraPercent() {
        return hraPercent;
    }

    public double getOtherAllowance() {
        return otherAllowance;
    }

    public double calculateHra() {
        return basicSalary * hraPercent / 100;
    }

    @Override
    public double calculateMonthlyPay() {
        return basicSalary + calculateHra() + otherAllowance;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Type       : Full-Time");
        System.out.printf("Basic      : %.2f%n", basicSalary);
        System.out.printf("HRA (%.1f%%) : %.2f%n", hraPercent, calculateHra());
        System.out.printf("Allowance  : %.2f%n", otherAllowance);
    }
}
