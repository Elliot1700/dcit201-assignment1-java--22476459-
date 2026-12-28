public class EmailNotification extends Notification {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) return false;
        int atIndex = r.indexOf('@');
        if (atIndex <= 0 || r.indexOf('@', atIndex + 1) != -1) return false; // single @, not first char
        int dotIndex = r.indexOf('.', atIndex + 1);
        return dotIndex > atIndex + 1 && dotIndex < r.length() - 1; // dot after @ and not last char
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
