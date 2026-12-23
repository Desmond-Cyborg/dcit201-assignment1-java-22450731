// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GT-101", "Toyota", 12, 2.00),
            new Taxi("GT-202", "Nissan", 5.00, true),
            new IntercityBus("GT-303", "Yutong", 50, 20.00, "STC"),
            new VipBus("GT-404", "Volvo", 40, 30.00, "VIP Express")
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
        }
    }
}