package org.example.StrategyPattern.BadCode;

public class WithoutStrategyPattern {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        paymentService.processpayment("CreditCard");
    }
}
