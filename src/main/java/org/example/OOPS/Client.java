package org.example.OOPS;

public class Client {
    public static void main(String[] args) {
        PaymentService ps = new PaymentService();
        ps.addPaymentMethod("ShahinDebitcard", new DebitCard("1234","Shahin bano"));
        ps.addPaymentMethod("SubhashDebitcard", new CredidCard("6789","Subhash Ahmad"));
        ps.addPaymentMethod("AmitUPI", new UPI("Amit@ybl"));

        ps.makePayment("ShahinDebitcard");
        ps.makePayment("SubhashDebitcard");
        ps.makePayment("AmitUPI");
    }
}
