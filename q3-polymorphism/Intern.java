// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 3

public class Intern extends Employee {
    public Intern(String name, String employeeId) {
        super(name, employeeId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}