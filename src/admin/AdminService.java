package admin;

import models.BankAccount;
import java.util.LinkedList;
import java.util.Queue;

public class AdminService {

    public Queue<String> billQueue = new LinkedList<>();
    public Queue<BankAccount> accountRequests = new LinkedList<>();
    public LinkedList<BankAccount> mainAccounts;
    public AdminService(LinkedList<BankAccount> mainAccounts) {
        this.mainAccounts = mainAccounts;
    }

    public void addBill(String bill) {
        billQueue.add(bill);
        System.out.println("Added bill: " + bill);
    }

    public void processBill() {
        if (!billQueue.isEmpty()) {
            System.out.println("Processing bill: " + billQueue.poll());
        } else {
            System.out.println("No bills");
        }
    }

    public void showBills() {
        System.out.println("Bills queue: " + billQueue);
    }

    public void addRequest(BankAccount acc) {
        accountRequests.add(acc);
        System.out.println("Request added: " + acc.username);
    }

    public void processRequest() {
        if (!accountRequests.isEmpty()) {

            BankAccount acc = accountRequests.poll();
            mainAccounts.add(acc);
            System.out.println("Account approved: " + acc.username);
        } else {
            System.out.println("No requests");
        }
    }

    public void showRequests() {
        System.out.println("Requests: " + accountRequests);
    }
}