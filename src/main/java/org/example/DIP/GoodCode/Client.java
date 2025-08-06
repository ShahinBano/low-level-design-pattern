package org.example.DIP.GoodCode;

public class Client {
    public static void main(String[] args) {
        NotificationService emailNotification = new NotificationService(new EmailService());
        emailNotification.notify("Your order has been shipped");

        NotificationService smsNotification = new NotificationService(new SMSService());
        emailNotification.notify("OTP : 12345");
    }
}
