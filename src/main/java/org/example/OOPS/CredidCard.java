package org.example.OOPS;

public class CredidCard extends Card{

    public CredidCard(String cardNo, String userName) {
        super(cardNo, userName);
    }

    @Override
    public void pay() {
        System.out.println("Making payment via CreditCard");
    }
}
