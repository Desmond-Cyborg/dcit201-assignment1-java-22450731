// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String phoneNumber, String message) {
        super(phoneNumber, message);
    }

    @Override
    protected boolean isValidRecipient() {
        return getRecipient().matches("\\+?[0-9]{10,15}");
    }

    @Override
    protected String getChannelName() {
        return "SMS";
    }

    public double calculateCost() {
        int messageLength = getMessage().length();
        int parts = (messageLength + 159) / 160;
        return parts * 0.05;
    }

    @Override
    public void schedule(String scheduledTime) {
        System.out.println("SMS scheduled for " + scheduledTime
                + " to " + getRecipient());
    }
}