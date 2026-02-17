package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("upi")
public class UpiPaymentService implements PaymentService {
    @Override
    public void makePayment(double amount){
        System.out.println("Payment done of Rs:"+amount +" using UPI");
    }
}
