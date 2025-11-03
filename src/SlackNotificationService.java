public class SlackNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending Slack: " + message);
    }
}
