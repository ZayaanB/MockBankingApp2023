/*
 * Name: Zayaan Bhanwadia
 * Date: December 22, 2024
 * Title: VP Bank Application
 * Description: Chequing Account Class of the VP Bank Application
 */

 public class ChequingAccount extends Account {

    public ChequingAccount(double balance) {
        super(balance);
    }

    public void processCheque(double amount) {
        // Determine if a fee should be added to transaction
        double fee;
        if (balance < 1000) {
            fee = 0.15;
        } 
        else {
            fee = 0;
        }

        // Process cheque if possible
        if (balance >= (amount + fee)) {
            balance -= (amount + fee);
            addTransaction("Cheque Processed", -amount);
        } 
        else {
            System.out.println("Insufficient funds to process cheque.");
        }
    }
}