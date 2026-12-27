// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String emailAddress, String message) {
        super(emailAddress, message);
    }

    @Override
    protected boolean isValidRecipient() {
        String email = getRecipient();
        int atPosition = email.indexOf('@');
        int dotPosition = email.lastIndexOf('.');

        return atPosition > 0
                && dotPosition > atPosition + 1
                && dotPosition < email.length() - 1;
    }

    @Override
    protected String getChannelName() {
        return "Email";
    }

    @Override
    public void schedule(String scheduledTime) {
        System.out.println("Email scheduled for " + scheduledTime
                + " to " + getRecipient());
    }
}