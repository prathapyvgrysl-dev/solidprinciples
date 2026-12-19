package com.solidprinciples.dependencyinveprinc.before;

public class ShoppingMall {

    private DebitCard debitCard;

    private CreditCard creditCard;

    public ShoppingMall(DebitCard debitCard)
    {
        this.debitCard=debitCard;
    }

    public void doPurchaseSomething(long amount)
    {
     debitCard.doTransaction(amount);
    }


     public static void main(String args[])
     {

         DebitCard debitCard = new DebitCard();
         CreditCard creditCard = new CreditCard();

       ShoppingMall mall = new ShoppingMall(debitCard);  // debit card

         mall.doPurchaseSomething(5000);

       //  ShoppingMall mall1 = new ShoppingMall(creditCard);  // credit card



     }



}
