// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 3

import java.util.Locale;

public class Employee {
    private final String name;
    private final String employeeId;
    protected final double baseSalary;

    public Employee(String name, String employeeId, double baseSalary) {
        this.name = name;
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getRole() {
        return "Employee";
    }

    public double calculatePay() {
        return baseSalary;
    }

    @Override
    public String toString() {
        return String.format(
                Locale.US,
                "%s: %s (%s) | Pay: GHS %.2f",
                getRole(), name, employeeId, calculatePay()
        );
    }
}