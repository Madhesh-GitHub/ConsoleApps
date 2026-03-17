package models;

public class Account{
    private int accountNumber;
    private int pin;
    private int balance;

    public Account(int a, int p, int b){
        accountNumber = a;
        pin = p;
        balance = b;
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public int getPin(){
        return pin;
    }

    public void setPin(int pin){
        this.pin = pin;
    }

    public int getBalance(){
        return balance;
    }

    public void setBalance(int balance){
        this.balance = balance;
    }
}