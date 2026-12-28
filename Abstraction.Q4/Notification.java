public abstract class Notification {

     private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods to be implemented by subclasses
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    // Template method (final so subclasses cannot change the core sending flow)
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: Invalid recipient '" + recipient + "'";
        }

        String preview = message.length() > 30
        ? message.substring(0, 30) + "..."
        : message;

        return String.format("Sent via %s to %s | Message: \"%s\" | Cost: GHS %.2f",
          getChannel(), recipient, preview, getCost());
    }
}

