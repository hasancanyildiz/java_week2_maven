package com.library.src;

public class EmailNotification implements NotificationService {
    @Override
    public void notify (String message){
        System.out.println("Email Notification :" + message);
    }
}
