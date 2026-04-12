import bank.BankService;
import admin.AdminService;
import atm.ATMService;
import models.BankAccount;

import java.util.Scanner;
import java.util.Stack;

public class Main {

    static BankService bankService = new BankService();
    static AdminService adminService = new AdminService();
    static ATMService atmService = new ATMService(bankService);

    static Stack<String> history = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initAccounts();

        int choice;

        do {
            System.out.println("\n1. Bank");
            System.out.println("2. ATM");
            System.out.println("3. Admin");
            System.out.println("4.   Exit");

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

    // ================= BANK =================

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
            System.out.println("All accounts displayed");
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
        System.out.println("Account added successfully");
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

    // ================= ATM =================

    static void atmMenu() {

        System.out.print("Username: ");
        String username = sc.nextLine();

        atmService.checkBalance(username);
        System.out.println("Balance checked");
    }

    // ================= ADMIN =================

    static void adminMenu() {

        System.out.println("\n1 Add bill");
        System.out.println("2 Process bill");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Bill name: ");
            String bill = sc.nextLine();

            adminService.addBill(bill);
            System.out.println("Bill added to queue");
        }

        if (choice == 2) {
            adminService.processBill();
            System.out.println("Bill processed");
        }
    }

    // ================= INIT =================

    static void initAccounts() {

        bankService.addAccount(new BankAccount("1", "Ali", 1000));
        bankService.addAccount(new BankAccount("2", "Sara", 2000));
        bankService.addAccount(new BankAccount("3", "John", 3000));
    }
}