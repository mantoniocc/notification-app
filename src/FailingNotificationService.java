public class FailingNotificationService implements NotificationService{

    @Override
    public void sendNotification(String message) {
        throw new RuntimeException("Simulated downstream outage");
    }
}
