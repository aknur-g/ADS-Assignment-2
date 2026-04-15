import bank.BankService;
import admin.AdminService;
import atm.ATMService;
import models.BankAccount;

import java.util.Scanner;
import java.util.Stack;

public class Main {

    static BankService bankService = new BankService();
    static AdminService adminService = new AdminService(bankService.accounts);
    static ATMService atmService = new ATMService(bankService);

    static Stack<String> history = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initAccounts();

        int choice;

        do {
            System.out.println("\n Banking System");
            System.out.println("\n1. Bank");
            System.out.println("2. ATM");
            System.out.println("3. Admin");
            System.out.println("4. Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    bankMenu();
                    break;

                case 2:
                    atmMenu();
                    break;

                case 3:
                    adminMenu();
                    break;
            }

        } while (choice != 4);

        System.out.println("System closed");
    }

    static void bankMenu() {

        System.out.println("\n1 Add account");
        System.out.println("2 Show accounts");
        System.out.println("3 Deposit");
        System.out.println("4 Withdraw");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) addAccount();
        if (choice == 2) {
            bankService.showAll();
            System.out.println("Accounts displayed");
        }
        if (choice == 3) deposit();
        if (choice == 4) withdraw();
    }

    static void addAccount() {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Account number: ");
        String number = sc.nextLine();

        System.out.print("Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        bankService.addAccount(new BankAccount(number, username, balance));
        System.out.println("Account added");
    }

    static void deposit() {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        bankService.deposit(username, amount);
        history.push("Deposit " + username);
        System.out.println("Deposit completed");
    }

    static void withdraw() {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        bankService.withdraw(username, amount);
        history.push("Withdraw " + username);
        System.out.println("Withdraw completed");
    }

    static void atmMenu() {

        System.out.print("Username: ");
        String username = sc.nextLine();

        atmService.checkBalance(username);
        System.out.println("Balance checked");
    }

    static void adminMenu() {

        System.out.println("\n1 Add bill");
        System.out.println("2 Process bill");
        System.out.println("3 Show bills");

        System.out.println("4 Add request");
        System.out.println("5 Process request");
        System.out.println("6 Show requests");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) addBill();

        if (choice == 2) {
            adminService.processBill();
            System.out.println("Bill processed");
        }

        if (choice == 3) {
            adminService.showBills();
        }

        if (choice == 4) addRequest();

        if (choice == 5) {
            adminService.processRequest();
            System.out.println("Request processed");
        }

        if (choice == 6) {
            adminService.showRequests();
        }
    }

    static void addBill() {

        System.out.print("Bill name: ");
        String bill = sc.nextLine();

        adminService.addBill(bill);
        System.out.println("Bill added");
    }

    static void addRequest() {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Account number: ");
        String number = sc.nextLine();

        System.out.print("Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        adminService.addRequest(new BankAccount(number, username, balance));
        System.out.println("Request submitted");
    }

    static BankAccount[] accountsArray;

    static void initAccounts() {

        accountsArray = new BankAccount[3];

        accountsArray[0] = new BankAccount("1", "Ali", 102000);
        accountsArray[1] = new BankAccount("2", "Sara", 200000);
        accountsArray[2] = new BankAccount("3", "John", 300000);

        for (BankAccount acc : accountsArray) {
            bankService.addAccount(acc);
        }
    }
}