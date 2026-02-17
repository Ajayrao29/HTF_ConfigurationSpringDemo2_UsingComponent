package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ExpenseTracker {
    PaymentService ps;
    NotificationService ns;

    @Autowired
    public ExpenseTracker(@Qualifier("upi") PaymentService ps, NotificationService ns) {
        this.ps = ps;
        this.ns = ns;
    }

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }

    public NotificationService getNs() {
        return ns;
    }

    public void setNs(NotificationService ns) {
        this.ns = ns;
    }


    public void payRent(double amount){
        if (ps == null) throw new IllegalStateException("PaymentService not initialized");
        System.out.println("Paying rent of Rs."+amount);
        ps.makePayment(amount);
        if (ns != null) ns.sendNotification("Rent payment of Rs."+amount+" completed");
    }

    public void rechargeBill(double amount){
        if (ps == null) throw new IllegalStateException("PaymentService not initialized");
        System.out.println("Recharging bill of Rs."+amount);
        ps.makePayment(amount);
        if (ns != null) ns.sendNotification("Recharge of Rs."+amount+" completed");
    }

    public void electricityBill(double amount){
        if (ps == null) throw new IllegalStateException("PaymentService not initialized");
        System.out.println("Paying electricity bill of Rs."+amount);
        ps.makePayment(amount);
        if (ns != null) ns.sendNotification("Electricity bill of Rs."+amount+" completed");
    }
}
