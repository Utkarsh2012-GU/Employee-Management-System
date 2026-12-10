package org.employee;

public class ContractEmployee extends Employee {

    private double dailyRate;
    private int payableDays;

    public ContractEmployee(int id, String name, String dept,
                            double dailyRate, int payableDays)
            throws InvalidEmployeeException {
        super(id, name, dept);                       // constructor chaining to parent
        if (dailyRate < 0) {
            throw new InvalidEmployeeException("Daily rate must not be negative.");
        }
        if (payableDays < 0 || payableDays > 31) {
            throw new InvalidEmployeeException("Payable days must be between 0 and 31.");
        }
        this.dailyRate = dailyRate;
        this.payableDays = payableDays;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public int getPayableDays() {
        return payableDays;
    }

    @Override
    public double calculateMonthlyPay() {
        return dailyRate * payableDays;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Type       : Contract");
        System.out.printf("Daily Rate : %.2f%n", dailyRate);
        System.out.println("Days       : " + payableDays);
    }
}
