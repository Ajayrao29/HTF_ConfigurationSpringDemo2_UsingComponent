package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("dc")
public class DebitCardPaymentService implements PaymentService {
    @Override
    public void makePayment(double amount){
        System.out.println("Payment done of Rs:"+amount +" using Debit Card");
    }
}
