package atm;

import bank.BankService;
import models.BankAccount;

public class ATMService {

    public BankService bankService;

    public ATMService(BankService bankService) {
        this.bankService = bankService;
    }

    // check balance
    public void checkBalance(String username) {

        BankAccount acc = bankService.findByUsername(username);

        if (acc != null) {
            System.out.println("Balance: " + acc.balance);
        } else {
            System.out.println("User not found");
        }
    }

    // withdraw money (ATM operation)
    public void withdraw(String username, double amount) {

        BankAccount acc = bankService.findByUsername(username);

        if (acc != null) {

            if (acc.balance >= amount) {
                acc.balance = acc.balance - amount;
                System.out.println("New balance: " + acc.balance);
            } else {
                System.out.println("Not enough balance");
            }

        } else {
            System.out.println("User not found");
        }
    }
}