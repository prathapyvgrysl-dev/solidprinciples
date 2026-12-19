package com.solidprinciples.singleresponsibility.before;

public class BankService {

    public static void main(String arhs[])
    {
          // Main Method Logic...
    }

    public long deposit(long amount,String accountNumber)
    {
        return 0;
    }

    public long withdraw(long amount,String accountNumber)
    {
        return 0;
    }

    public void printPassbook()
    {

    }

    public void getLoanInterestInformation(String loanType)
    {
      if(loanType.equals("HomeLoan")){

      }else if(loanType.equals("PersonalLoan")){

      }else if(loanType.equals("Car")){

      }
    }

    public void sendOTP(String medium)
    {
        if(medium.equals("Email"))
        {

        }else if(medium.equals("SMS"))
        {

        }
    }



}
