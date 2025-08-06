package org.example.OOPS;

public abstract class Card implements PaymentMethod{
    //public static void main(String[] args) {
        //System.out.println("Hello world!");
    //}


    private String cardNo;
    private  String userName;

    public Card(String cardNo, String userName) {
        this.cardNo = cardNo;
        this.userName = userName;
    }

    public String getCardNo() {
        return cardNo;
    }

    public Card setCardNo(String cardNo) {
        this.cardNo = cardNo;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public Card setUserName(String userName) {
        this.userName = userName;
        return this;
    }
}