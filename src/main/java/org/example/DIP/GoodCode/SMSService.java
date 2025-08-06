package org.example.DIP.GoodCode;

public class SMSService implements NotificationChannel{
    @Override
    public void send(String msg) {
        System.out.println("Sendin SMS + "+msg);
    }
}
