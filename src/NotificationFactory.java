import java.util.Map;
import java.util.function.Supplier;

public class NotificationFactory {
    private final Map<NotificationType, Supplier<NotificationService>> registry;

    public NotificationFactory(){
        this.registry = Map.of(
                NotificationType.EMAIL, EmailNotificationService::new,
                NotificationType.SMS, SmsNotificationService::new,
                NotificationType.SLACK, SlackNotificationService::new
        );
    }

    public NotificationService create(NotificationType type){
        Supplier<NotificationService> supplier = registry.get(type);
        if (supplier == null) {
            throw new UnsupportedNotificationTypeException("Unsupported type: " + type);
        }
        return supplier.get();
    }
}
