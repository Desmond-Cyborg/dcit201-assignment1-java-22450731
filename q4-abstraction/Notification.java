// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 4
public abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient == null ? "" : recipient.trim();
        this.message = message == null ? "" : message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    protected abstract boolean isValidRecipient();

    protected abstract String getChannelName();

    public final boolean isValid() {
        return !recipient.isBlank()
                && !message.isBlank()
                && isValidRecipient();
    }

    public final void send() {
        if (!isValid()) {
            System.out.println(getChannelName()
                    + " notification rejected: invalid recipient or message.");
            return;
        }

        String preview = message.length() <= 30
                ? message
                : message.substring(0, 30) + "...";

        System.out.println(getChannelName() + " sent to "
                + recipient + ": " + preview);
    }
}