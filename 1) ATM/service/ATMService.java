package service;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import models.Account;

public class ATMService {
    Scanner in = new Scanner(System.in);
    public HashMap<Integer, Account> accounts = new HashMap<>();

    public  void createAccount(){
        System.out.println("Enter the Account Number: ");
        int acc_num = in.nextInt();
        if(accounts.containsKey(acc_num)){
            System.out.println("Account already exist");
            return;
        }
        accounts.put(acc_num, new Account(acc_num, 1234, 0));
        System.out.println("Account with account number - " + acc_num +" has been created!");
    }

    public void withdraw(int acc_num, int pin){
        System.out.println("Enter Amount: ");
        int amount = in.nextInt();
        int balance = accounts.get(acc_num).getBalance();
        if(amount > balance){
            System.out.println("Insufficient Balance!");
            return;
        }
        if(amount % 100 == 0){
            accounts.get(acc_num).setBalance(balance - amount);
            System.out.println("Amount withdrawn");
        }
        else{
            System.out.println("Invalid combination of Amount!");
        }
    }

    public  void deposit(int acc_num, int pin){
        System.out.println("Enter Amount: ");
        int amount = in.nextInt();
        if(amount % 100 == 0){
            int balance = accounts.get(acc_num).getBalance();
            accounts.get(acc_num).setBalance(balance + amount);
            System.out.println("Amount deposited!");
        }
        else{
            System.out.println("Invalid combination of Amount!");
        }
    }

    public  void balance(int acc_num, int pin){
        System.out.println("Your balance: " + accounts.get(acc_num).getBalance());
    }



    public void pinChange(int acc_num, int pin){
        System.out.println("Enter your OLD pin: ");
        int old = in.nextInt();
        if(old == pin){
            System.out.println("Enter your new pin: ");
            int newPin = in.nextInt();
            if(newPin > 9999){
                System.out.println("Pin should be of 4 digit! So retry Again!");
                return;
            }
            System.out.println("Re-enter the new pin: ");
            int reNewPin = in.nextInt();
            if(newPin == reNewPin){
                accounts.get(acc_num).setPin(newPin);
                System.out.println("Your new pin set successfully!");
            }
            else{
                System.out.println("Pin mismatch, do again!");
                return;
            }
        }

    }

    public void transferMoney(int acc_num, int pin){
        System.out.println("Enter the account number to send them money: ");
        int account = in.nextInt();
        if(!accounts.containsKey(account)){
            System.out.println("Account not exist, try again!");
            return;
        }
        System.out.println("Enter the amount to be transfered: ");
        int amount = in.nextInt();
        if(accounts.get(acc_num).getBalance() >= amount){
            accounts.get(acc_num).setBalance(accounts.get(acc_num).getBalance()-amount);
            accounts.get(account).setBalance(accounts.get(account).getBalance()+amount);
            System.out.println("Money Transfered Successfully!");
        }
        else{
            System.out.println("Insufficient Balance!");
            return;
        }
    }

    public  void viewUsers(){
        for(Map.Entry<Integer, Account> entry: accounts.entrySet()){
            System.out.println("Account Number: " + entry.getKey());
            System.out.println("Account's Balance: " + entry.getValue().getBalance());
        }
    }
}