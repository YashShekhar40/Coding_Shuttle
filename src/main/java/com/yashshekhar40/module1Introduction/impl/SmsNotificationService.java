package com.yashshekhar40.module1Introduction.impl;

import com.yashshekhar40.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Qualifier("SmsNotif")
//@ConditionalOnProperty(name = "Notification.type", havingValue = "sms")
public class SmsNotificationService implements NotificationService
{
    public void send(String message)
    {
        System.out.print("Sending Sms..." + message);
    }
}
