// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Ama", "EMP001", 3000.0),
            new HourlyEmployee("Kofi", "EMP002", 160.0, 25.0),
            new CommissionEmployee("Abena", "EMP003", 2000.0, 10000.0, 0.05),
            new Intern("Yaw", "EMP004")
        };

        for (Employee employee : employees) {
            System.out.println(Payroll.describe(employee));
        }

        System.out.printf("Default bonus: GHS %.2f%n",
                Payroll.calculateBonus(employees[0]));
        System.out.printf("Custom bonus: GHS %.2f%n",
                Payroll.calculateBonus(employees[1], 0.15));

        System.out.printf("Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(employees));
    }
}