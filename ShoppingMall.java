package com.solidprinciples.dependencyinveprinc.after;

import com.solidprinciples.dependencyinveprinc.after.CreditCard;
import com.solidprinciples.dependencyinveprinc.after.DebitCard;

public class ShoppingMall {

    private BankCard bankCard;



    public ShoppingMall(BankCard bankCard)
    {
        this.bankCard=bankCard;
    }

    public void doPurchaseSomething(long amount)
    {
        bankCard.doTransaction(amount);
    }


    public static void main(String args[])
    {

         BankCard bankCard = new DebitCard();

        ShoppingMall mall = new ShoppingMall(bankCard);  // debit card

        mall.doPurchaseSomething(5000);

        //  ShoppingMall mall1 = new ShoppingMall(creditCard);  // credit card



    }



}
