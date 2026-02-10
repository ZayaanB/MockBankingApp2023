/*
 * Name: Zayaan Bhanwadia
 * Date: December 22, 2024
 * Title: VP Bank Application
 * Description: Credit Card Class of the VP Bank Application
 */

 public class CreditCard extends Account {
    // Credit card constructor
    public CreditCard(double balance) {
        super(balance);
    }

    // Balance methods
    public void processPurchase(double amount) {
        balance -= amount;
        addTransaction("Purchase", -amount);
    }

    public void processPayment(double amount) {
        balance += amount;
        addTransaction("Payment", amount);
    }
}