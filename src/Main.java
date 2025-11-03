public class Main {
    public static void main(String[] args) {
        NotificationType type = NotificationType.SMS;
        NotificationService svc = NotificationFactory.create(type);
        svc.sendNotification("Hello World!!!");
    }
}