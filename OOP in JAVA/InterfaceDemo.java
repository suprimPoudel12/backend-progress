interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    String email;

    EmailNotification(String email) {
        this.email = email;
    }

    @Override
    public void send(String message) {
        System.out.println("Email sent to " + email + " : " + message);
    }
}

class SMSNotification implements Notification {
    String phoneNumber;

    SMSNotification(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send(String message) {
        System.out.println("SMS sent to " + phoneNumber + " : " + message);
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Notification[] notifications = {
                new EmailNotification("suprimpoudel44@gmail.com"),
                new SMSNotification("9866615300")
        };
        for (Notification n : notifications) {
            n.send("OTP is 2026");
        }
    }
}