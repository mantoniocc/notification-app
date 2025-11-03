import java.util.logging.Logger;

public class Notifier {
    private static final Logger log = Logger.getLogger(Notifier.class.getName());
    private final NotificationFactory factory;
    private static final int MIN_LENGTH = 5;
    private static final int MAX_LENGTH = 280;

    public Notifier(NotificationFactory factory){
        this.factory = factory;
    }

    public void send(NotificationType type, String message){
        if (message == null || message.isBlank()){
            throw new IllegalArgumentException("Message must not be blank");
        }
        if (message.length() < MIN_LENGTH || message.length() > MAX_LENGTH){
            throw new IllegalArgumentException("Message length should be > " + MIN_LENGTH + " and < " + MAX_LENGTH);
        }

        log.info(() -> "Dispatching " + type + " notification");
        NotificationService svc = factory.create(type);

        try{
            svc.sendNotification(message);
            log.info("Dispatched " + type + " notification successfully");
        } catch (RuntimeException ex){
            log.severe(() -> "Failed to dispatch " + type + ": " + ex.getMessage());
            throw new NotificationDeliveryException("Delivery failed for " + type, ex);
        }

    }
}
