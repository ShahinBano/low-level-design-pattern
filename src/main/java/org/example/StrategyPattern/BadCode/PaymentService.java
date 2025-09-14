package org.example.StrategyPattern.BadCode;

public class PaymentService {
    public void processpayment(String paymentMethod){

        if(paymentMethod.equals("CreditCard")){
            System.out.println("Making payment via credit card");
        } else if (paymentMethod.equals("DebitCard")){
            System.out.println("Making payment via debit card");
        }else {
            System.out.println("Unsupported payment methodd");
        }
    }
}
