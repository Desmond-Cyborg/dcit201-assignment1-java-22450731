// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        SmsNotification sms = new SmsNotification(
                "+233241234567",
                "Your appointment is confirmed. Please arrive ten minutes early."
        );

        EmailNotification email = new EmailNotification(
                "ama@example.com",
                "Your monthly account statement is ready to view."
        );

        PushNotification push = new PushNotification(
                "tok_123456789",
                "You have a new message."
        );

        EmailNotification invalidEmail = new EmailNotification(
                "not-an-email",
                "This notification has an invalid email address."
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidEmail);

        System.out.println("Sending notifications:");
        service.sendAll();

        System.out.printf("SMS cost: GHS %.2f%n", sms.calculateCost());

        System.out.println("\nScheduling supported notifications:");
        service.scheduleAll("2026-12-28 09:00");
    }
}
