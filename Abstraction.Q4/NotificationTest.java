public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // At least one of each type
        service.add(new SmsNotification("0244123456", "Your exam results are ready."));
        service.add(new EmailNotification("student@university.edu.gh", "Please check your portal for the updated timetable."));

        // One with an invalid recipient
        service.add(new EmailNotification("invalid-email.com", "This should fail."));

        // One SMS longer than 160 characters (tests truncation + multi-block cost)
        String longSms = "Dear Student, please note that the faculty meeting scheduled for Friday has been moved to the main auditorium at 10:00 AM sharp. Attendance is mandatory for all class representatives.";
        service.add(new SmsNotification("0555987654", longSms));

        System.out.println("=== SENDING ALL NOTIFICATIONS ===");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n=== SCHEDULING ALL SCHEDULABLE VALID NOTIFICATIONS ===");
        service.scheduleAll("2025-05-10 09:00");
    }
}