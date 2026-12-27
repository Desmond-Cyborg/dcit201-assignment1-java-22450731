// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public void sendAll() {
        for (Notification notification : notifications) {
            notification.send();
        }
    }

    public void scheduleAll(String scheduledTime) {
        for (Notification notification : notifications) {
            if (notification.isValid()
                    && notification instanceof Schedulable schedulable) {
                schedulable.schedule(scheduledTime);
            }
        }
    }
}