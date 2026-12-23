// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 3

public class CommissionEmployee extends Employee {
    private final double sales;
    private final double commissionRate;

    public CommissionEmployee(String name, String employeeId,
                              double baseSalary, double sales,
                              double commissionRate) {
        super(name, employeeId, baseSalary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission Employee";
    }

    @Override
    public double calculatePay() {
        return baseSalary + sales * commissionRate;
    }
}