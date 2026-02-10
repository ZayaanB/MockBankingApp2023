/*
 * Name: Zayaan Bhanwadia
 * Date: December 22, 2024
 * Title: VP Bank Application
 * Description: Transaction Class of the VP Bank Application
 */

 public class Transaction {
    private String description;
    private double amount;
    private double resultingBalance;

    // Transaction constructor
    public Transaction(String description, double amount, double resultingBalance) {
        this.description = description;
        this.amount = amount;
        this.resultingBalance = resultingBalance;
    }

    // Printing our balance with all details
    @Override
    public String toString() {
        return description + ": " + amount + " (Balance: " + resultingBalance + ")";
    }
}
