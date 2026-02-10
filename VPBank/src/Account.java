/*
 * Name: Zayaan Bhanwadia
 * Date: December 22, 2024
 * Title: VP Bank Application
 * Description: Account Abstract Class of the VP Bank Application
 */

import java.util.*;

public abstract class Account {
    // Protected variables allowing access in subclasses
    protected double balance;
    protected ArrayList<Transaction> transactions;

    // Account creation
    public Account(double balance) {
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    // Account balance functions
    public void deposit(double amount) {
        
        balance += amount;
        addTransaction("Deposit", amount);
    }

    public void withdraw(double amount) {
        // Ensure sufficient funds before withdrawing
        if (balance >= amount) {
            balance -= amount;
            addTransaction("Withdraw", -amount);
        } 
        
        // App class also returns a pop up error
        else {
            System.out.println("Insufficient funds.");
        }
    }

    public void transfer(Account other, double balance) {
        this.withdraw(balance);
        other.deposit(balance);
    }

    public void addTransaction(String description, double amount) {
        // Only storing last 5 transactions
        transactions.add(new Transaction(description, amount, balance));
        if (transactions.size() > 5) {
            transactions.remove(0);
        }
    }

    // Return transactions as a String (current program run only)
    public String viewTransactions() {
        String returnString = "";

        for(int i = 0; i < transactions.size(); i ++) {
            returnString += transactions.toString() + "<br>";
        }
        return returnString;
    }

    public double getBalance() {
        return balance;
    }
}

