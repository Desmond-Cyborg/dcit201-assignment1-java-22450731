// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 3

public class Payroll {
    public static double totalPayroll(Employee[] employees) {
        double total = 0.0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee employee, double rate) {
        return employee.calculatePay() * rate;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourlyEmployee) {
            return hourlyEmployee.getRole() + " — " + hourlyEmployee;
        } else if (employee instanceof CommissionEmployee commissionEmployee) {
            return commissionEmployee.getRole() + " — " + commissionEmployee;
        } else if (employee instanceof Intern intern) {
            return intern.getRole() + " — " + intern;
        }

        return employee.getRole() + " — " + employee;
    }
}