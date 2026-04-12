package admin;

import models.BankAccount;
import java.util.LinkedList;
import java.util.Queue;

public class AdminService {

    // Queue for bills (FIFO)
    public Queue<String> billQueue = new LinkedList<>();

    // Queue for account requests
    public Queue<BankAccount> requestQueue = new LinkedList<>();

    // add bill
    public void addBill(String bill) {
        billQueue.add(bill);
        System.out.println("Bill added");
    }

    // process bill
    public void processBill() {

        if (!billQueue.isEmpty()) {
            System.out.println("Processing: " + billQueue.poll());
        } else {
            System.out.println("No bills");
        }
    }

    // show bills
    public void showBills() {
        System.out.println("Bills: " + billQueue);
    }
}