import java.util.List;

/**
 * Q9. Notification Service
 * Hierarchical inheritance with polymorphic copy() / copy constructors so any
 * previous notification can be resent as an exact duplicate retaining all
 * channel-specific metadata, plus SMS character-limit truncation.
 */
public class Q09_NotificationService {

    static abstract class Notification {
        private final String recipient;
        private final String message;

        protected Notification(String recipient, String message) {
            this.recipient = recipient;
            this.message = message;
        }

        protected Notification(Notification other) {
            this(other.recipient, other.message);
        }

        public String getRecipient() {
            return recipient;
        }

        public String getMessage() {
            return message;
        }

        public abstract Notification copy();

        public abstract void send();
    }

    static class EmailNotification extends Notification {
        private final String subject;
        private final boolean hasAttachment;

        public EmailNotification(String recipient, String message,
                                 String subject, boolean hasAttachment) {
            super(recipient, message);
            this.subject = subject;
            this.hasAttachment = hasAttachment;
        }

        public EmailNotification(EmailNotification other) {
            super(other);
            this.subject = other.subject;
            this.hasAttachment = other.hasAttachment;
        }

        @Override
        public EmailNotification copy() {
            return new EmailNotification(this);
        }

        @Override
        public void send() {
            System.out.printf("[EMAIL] To: %s | Subject: \"%s\" | Attachment: %s | Body: %s%n",
                    getRecipient(), subject, hasAttachment ? "Yes" : "No", getMessage());
        }
    }

    static class SMSNotification extends Notification {
        private final String phoneNumber;
        private final int characterLimit;

        public SMSNotification(String recipient, String message,
                               String phoneNumber, int characterLimit) {
            super(recipient, truncate(message, characterLimit));
            if (characterLimit < 0) {
                throw new IllegalArgumentException("characterLimit must be non-negative");
            }
            this.phoneNumber = phoneNumber;
            this.characterLimit = characterLimit;
        }

        public SMSNotification(SMSNotification other) {
            super(other);
            this.phoneNumber = other.phoneNumber;
            this.characterLimit = other.characterLimit;
        }

        private static String truncate(String text, int limit) {
            if (text == null || limit < 0) {
                return "";
            }
            return text.length() <= limit ? text : text.substring(0, limit);
        }

        @Override
        public SMSNotification copy() {
            return new SMSNotification(this);
        }

        @Override
        public void send() {
            System.out.printf("[SMS]   To: %s (%s) | Limit: %d (len=%d) | Text: %s%n",
                    getRecipient(), phoneNumber, characterLimit, getMessage().length(), getMessage());
        }
    }

    static class PushNotification extends Notification {
        private final String deviceId;
        private final String priority;

        public PushNotification(String recipient, String message,
                                String deviceId, String priority) {
            super(recipient, message);
            this.deviceId = deviceId;
            this.priority = priority;
        }

        public PushNotification(PushNotification other) {
            super(other);
            this.deviceId = other.deviceId;
            this.priority = other.priority;
        }

        @Override
        public PushNotification copy() {
            return new PushNotification(this);
        }

        @Override
        public void send() {
            System.out.printf("[PUSH]  To: %s | Device: %s | Priority: %s | Alert: %s%n",
                    getRecipient(), deviceId, priority, getMessage());
        }
    }

    public static void main(String[] args) {
        String alertMessage = "Your order #ORD-4829 has shipped and will arrive tomorrow by 5 PM.";

        List<Notification> channels = List.of(
                new EmailNotification("user@example.com", alertMessage, "Order Shipped", true),
                new SMSNotification("Priya", alertMessage, "+91-9876543210", 35),
                new PushNotification("Priya", alertMessage, "dev-pixel-9a", "HIGH")
        );

        System.out.println("=== Sending Original Notifications Across All 3 Channels ===");
        for (Notification n : channels) {
            n.send();
        }

        System.out.println("\n=== Resending Copies (Preserving Channel-Specific Details) ===");
        for (Notification previous : channels) {
            Notification resent = previous.copy();
            assert resent != previous;
            assert resent.getClass() == previous.getClass();
            resent.send();
        }

        assert channels.get(1).getMessage().length() == 35;
    }
}
