import java.util.Scanner;
class Notification {
    String recipient;
    Notification(String recipient) { this.recipient = recipient; }
    void send() { }
}
class EmailNotification extends Notification {
    EmailNotification(String recipient) { super(recipient); }
    void send() { System.out.println("Email sent to " + recipient); }
}
class SMSNotification extends Notification {
    SMSNotification(String recipient) { super(recipient); }
    void send() { System.out.println("SMS sent to " + recipient); }
}
public class NotificationOverriding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next(), recipient = sc.next();
        Notification notification = type.equalsIgnoreCase("E")
                ? new EmailNotification(recipient) : new SMSNotification(recipient);
        notification.send();
    }
}
