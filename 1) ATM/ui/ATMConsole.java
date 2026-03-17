package ui;

import java.util.Scanner;

import service.ATMService;

public class ATMConsole {
    Scanner in = new Scanner(System.in);
    ATMService atm = new ATMService();

    public void start(){
        while(true){
            System.out.println("Welcome to Bank of Madhesh");
            System.out.println("Are you User/Admin: ");
            String choice = in.nextLine().toLowerCase();
            if(choice.equals("admin")){
                System.out.println("Enter Admin ID: ");
                int adminId = in.nextInt();
                System.out.println("Enter Admin Pass: ");
                int adminPass = in.nextInt();
                if(adminId == 1 && adminPass == 123){
                    adminMenu();
                }
                else{
                    System.out.println("Invalid credentials! Try again!");
                }
            }
            else if(choice.equals("user")){
                System.out.println("Enter Account Number: ");
                int acc_num = in.nextInt();
                System.out.println("Enter 4 digit PIN: ");
                int pin = in.nextInt();
                if(atm.accounts.containsKey(acc_num) && atm.accounts.get(acc_num).getPin() == pin){

                    userMenu(acc_num, pin);
                }
                else{
                    System.out.println("Invalid credentials! Try again!");
                }
            }
            else{
                System.out.println("Invalid choice! Try Again!");
            }
        }
    }
    void adminMenu(){
        while(true){
            System.out.println("Menu of Admin:");
            System.out.println("1. Create user");
            System.out.println("2. View All users");
            System.out.println("3. Exit");
            System.out.println("Enter your choice (1, 2 or 3): ");
            int choice  = in.nextInt();
            switch(choice){
                case 1:
                    atm.createAccount();
                    break;
                case 2:
                    atm.viewUsers();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Enter the valid choice!");
            }
        }
    }
    void userMenu(int acc_num, int pin){
        while(true){
            System.out.println("Menu of User:");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. View Balance");
            System.out.println("4. Pin Change");
            System.out.println("5. Transfer Money");
            System.out.println("6. Exit");
            System.out.println("Enter your choice (1/2/3/4/5): ");
            int choice = in.nextInt();
            switch(choice){
                case 1:
                    atm.withdraw(acc_num, pin);
                    break;
                case 2:
                    atm.deposit(acc_num, pin);
                    break;
                case 3:
                    atm.balance(acc_num, pin);
                    break;
                case 4:
                    atm.pinChange(acc_num, pin);
                    break;
                case 5:
                    atm.transferMoney(acc_num, pin);
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}