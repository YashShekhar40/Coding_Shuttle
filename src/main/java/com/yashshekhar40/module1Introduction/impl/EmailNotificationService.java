package com.yashshekhar40.module1Introduction.impl;

import com.yashshekhar40.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Component;

@Component
@Qualifier("EmailNotif")
//@ConditionalOnProperty(name = "Notification.type", havingValue = "email")
public class EmailNotificationService implements NotificationService
{
    public void send(String message)
    {
        System.out.print("Sending Email.... " + message);
    }
}
