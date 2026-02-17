package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext ctxt = new AnnotationConfigApplicationContext(MySpringConfiguration.class);

        ExpenseTracker tracker = ctxt.getBean(ExpenseTracker.class);
        tracker.payRent(5000);
        tracker.rechargeBill(500);
    }
}

