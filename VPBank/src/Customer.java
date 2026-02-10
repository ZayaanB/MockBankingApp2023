/*
 * Name: Zayaan Bhanwadia
 * Date: December 22, 2024
 * Title: VP Bank Application
 * Description: Customer Class of the VP Bank Application
 */

import java.time.LocalDate;
import java.util.*;

public class Customer {

    Scanner scanner = new Scanner(System.in);

    // Customer profile information
    private String firstName;
    private String lastName;
    private String sinNum;
    private String emailAddress;
    private String phoneNumber;
    private LocalDate birthDate;
    private String address;

    // Private information
    private String password;

    // Customer account information
    private ChequingAccount chequingAccount;
    private SavingAccount savingAccount;
    private CreditCard creditCard;

    // Creating customer object
    public Customer(String firstName, String lastName, String sinNum, String emailAddress, String phoneNumber, LocalDate birthDate, String address, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.sinNum = sinNum;
        this.emailAddress = emailAddress;
        this.phoneNumber = phoneNumber;
        this.birthDate = birthDate;
        this.address = address;
        this.password = password;
    }

    // Used for checking if customer is allowed a credit card
    public boolean isOver18() {
        return LocalDate.now().minusYears(18).isAfter(birthDate);
    }

    // Opening accounts
    public void openAccount(String type, double balance) {

        if (type.equalsIgnoreCase("Chequing")) {
            System.out.println(savingAccount);
            if (chequingAccount == null) {
                chequingAccount = new ChequingAccount(balance);
            }
        } 

        else if (type.equalsIgnoreCase("Saving")) {
            System.out.println("2");
            if (savingAccount == null) {
                savingAccount = new SavingAccount(balance);
            }
        }

        else if (type.equalsIgnoreCase("CreditCard")) {
            // Ensure customer is old enough
            if (creditCard == null && isOver18()) {
                creditCard = new CreditCard(balance);
            }
        }
    }

    // Closing accounts
    public void cancelAccount(String type) {
        if (type.replaceAll("\\W", "").equalsIgnoreCase("chequing")) {
            chequingAccount = null;
        } 
        
        else if (type.replaceAll("\\W", "").equalsIgnoreCase("saving")) {
            savingAccount = null;
        } 
        
        else if (type.replaceAll("\\W", "").equalsIgnoreCase("CreditCard")) {
            // credit card balance must be paid off before closing
            if (creditCard != null && creditCard.getBalance() == 0) {
                creditCard = null;
            }
        }
    }

    // Access account
    public Account getAccount(String accountType) {
        if (accountType.replaceAll("\\W", "").equalsIgnoreCase("savings")) {
            return savingAccount;
        }
        else if(accountType.replaceAll("\\W", "").equalsIgnoreCase("CreditCard")) {
            return creditCard;
        }
        else {
            return chequingAccount;
        }

    }

    // Getters and for customer information
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSIN() {
        return sinNum;
    }

    public String getEmailString() {
        return emailAddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getAddress() {
        return address;
    }

    public CreditCard getCreditCard() {
        return creditCard;
    }

    public SavingAccount getSavingAccount() {
        return savingAccount;
    }

    public ChequingAccount getChequingAccount() {
        return chequingAccount;
    }
 
    // Testing purposes
    @Override
    public String toString() {
        return lastName + " " + firstName + "\n" + sinNum +  "\n" + emailAddress + "\n" + phoneNumber + "\n" + birthDate + "\n" + address + "\n";
    }
}
