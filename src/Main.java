public class Main {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();
        Notifier notifier = new Notifier(factory);

        notifier.send(NotificationType.EMAIL, "Hello from Email!");
        notifier.send(NotificationType.SMS, "Hello from SMS!");
        notifier.send(NotificationType.SLACK, "Hello from Slack!");

        // notifier.send(NotificationType.SLACK, ""); // throws IllegalArgumentException
        // notifier.send(NotificationType.SMS, "x"); // throws IllegalArgumentException
    }
}