package bank;

import models.BankAccount;
import java.util.LinkedList;

public class BankService {

    public LinkedList<BankAccount> accounts = new LinkedList<>();

    // Task 1

    // add account
    public void addAccount(BankAccount acc) {
        accounts.add(acc);
        System.out.println("Account added");
    }

    // show all accounts
    public void showAll() {
        for (BankAccount acc : accounts) {
            System.out.println(
                    acc.accountNumber + "-" +
                            acc.username + "-" +
                            acc.balance
            );
        }
    }

    // search by username
    public BankAccount findByUsername(String username) {

        for (BankAccount acc : accounts) {
            if (acc.username.equals(username)) {
                return acc;
            }
        }
        return null;
    }

    // Task 2

    // deposit
    public void deposit(String username, double amount) {

        BankAccount acc = findByUsername(username);

        if (acc != null) {
            acc.balance = acc.balance + amount;
            System.out.println("New balance: " + acc.balance);
        }
    }

    // withdraw
    public void withdraw(String username, double amount) {

        BankAccount acc = findByUsername(username);

        if (acc != null) {

            if (acc.balance >= amount) {
                acc.balance = acc.balance - amount;
                System.out.println("New balance: " + acc.balance);
            } else {
                System.out.println("Not enough balance");
            }
        }
    }
}
