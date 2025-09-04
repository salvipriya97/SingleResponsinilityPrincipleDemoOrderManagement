package com.ecom.notification;

public class SmsNotification implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("Sending sms notification..");
    }
}
