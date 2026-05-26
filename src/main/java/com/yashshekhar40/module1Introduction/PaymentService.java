package com.yashshekhar40.module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.boot.SpringApplication;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//@Component
@Service
public class PaymentService {
    public void pay()
    {
        System.out.println("Paying....");
    }

    @PostConstruct
    public void afterIntia()
    {
        System.out.println("Before Paying.....");

    }

    @PreDestroy
    public void beforeDestr()
    {
        System.out.println("After Payment is done!!!");

    }

}
