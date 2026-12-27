// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 4
public class PushNotification extends Notification {
    public PushNotification(String deviceToken, String message) {
        super(deviceToken, message);
    }

    @Override
    protected boolean isValidRecipient() {
        return getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    @Override
    protected String getChannelName() {
        return "Push notification";
    }
}