public class Main {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();
        NotificationService svc = factory.create(NotificationType.SMS);
        svc.sendNotification("Hello World!");
    }
}