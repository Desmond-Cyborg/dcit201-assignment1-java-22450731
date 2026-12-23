// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 3

public class HourlyEmployee extends Employee {
    private final double hoursWorked;
    private final double hourlyRate;

    public HourlyEmployee(String name, String employeeId,
                          double hoursWorked, double hourlyRate) {
        super(name, employeeId, 0.0);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public String getRole() {
        return "Hourly Employee";
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}