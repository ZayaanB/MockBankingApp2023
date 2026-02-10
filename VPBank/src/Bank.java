/*
 * Name: Zayaan Bhanwadia
 * Date: December 22, 2024
 * Title: VP Bank Application
 * Description: Bank Class of the VP Bank Application
 */

import java.util.*;
import java.io.*;
import java.time.LocalDate;

public class Bank {
    private ArrayList<Customer> customers;
    private String dataFile;
    private String adminUsername;
    private String adminPassword;

    // Create bank at the start of the application and load data
    public Bank(String dataFile) {
        this.customers = new ArrayList<Customer>();
        this.adminUsername = "ZayaanB";
        this.adminPassword = "Password123";
        this.dataFile = dataFile;

        readFile(this.dataFile);
    }


    // Admin details

    public String getAdminUsername() {
        return adminUsername;
    }

    public String getAdminPassword() {
        return adminPassword;
    }


    // Customer manipulation methods

    public void addCustomer(Customer customer) {
        if (customers.size() < 50) {
            customers.add(customer);
        } else {
            System.out.println("Cannot add more customers. Maximum limit reached.");
        }
    }

    public void deleteCustomer(String SIN) {

        for (int i = 0; i < customers.size(); i++) {
            if(customers.get(i).getSIN().equals(SIN)) {
                customers.remove(i);
            }
        }
    }


    // Sorting customers by name using selection sort
    public void sortCustomersByName() {
        for (int i = 0; i < customers.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < customers.size(); j++) {
                Customer c1 = customers.get(j);
                Customer c2 = customers.get(minIndex);
                int lastNameComparison = c1.getLastName().compareToIgnoreCase(c2.getLastName());

                if (lastNameComparison < 0 || (lastNameComparison == 0 && c1.getFirstName().compareToIgnoreCase(c2.getFirstName()) < 0)) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                Customer temp = customers.get(i);
                customers.set(i, customers.get(minIndex));
                customers.set(minIndex, temp);
            }
        }
    }

    // Sorting customers by SIN using insertion sort
    public void sortCustomersBySIN() {
        for (int i = 1; i < customers.size(); i++) {
            Customer key = customers.get(i);
            int j = i - 1;
            while (j >= 0 && customers.get(j).getSIN().compareTo(key.getSIN()) > 0) {
                customers.set(j + 1, customers.get(j));
                j--;
            }
            customers.set(j + 1, key);
        }
    }


    // Customer searching methods

    public Customer binarySearchBySIN(String SIN) {
        sortCustomersBySIN(); // Ensure the list is sorted by SIN
        return binarySearchBySINHelper(SIN, 0, customers.size() - 1);
    }
    
    // Recursive approaches to binary search
    private Customer binarySearchBySINHelper(String SIN, int low, int high) {
        if (low > high) {
            return null; // Base case: Customer not found
        }
    
        int mid = (low + high) / 2;
        Customer midCustomer = customers.get(mid);
    
        int comparison = midCustomer.getSIN().compareTo(SIN);
        if (comparison == 0) {
            return midCustomer; // Customer found
        } 
        else if (comparison < 0) {
            return binarySearchBySINHelper(SIN, mid + 1, high); // Search the right half
        } 
        else {
            return binarySearchBySINHelper(SIN, low, mid - 1); // Search the left half
        }
    }

    public Customer binarySearchByName(String firstName, String lastName) {
        sortCustomersByName(); // Ensure the list is sorted by name
        int low = 0;
        int high = customers.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            Customer midCustomer = customers.get(mid);

            int lastNameComparison = midCustomer.getLastName().compareToIgnoreCase(lastName);

            // First name is the same then check last name
            if (lastNameComparison == 0) {
                int firstNameComparison = midCustomer.getFirstName().compareToIgnoreCase(firstName);

                if (firstNameComparison == 0) {
                    return midCustomer; // full name matches
                } 
                else if (firstNameComparison < 0) {
                    low = mid + 1;
                } 
                else {
                    high = mid - 1;
                }
            } 
            
            else if (lastNameComparison < 0) {
                low = mid + 1;
            } 
            
            else {
                high = mid - 1;
            }
        }
        return null; // customer not found
    }

    // Display all customers names and SINs in one string
    public String displayAllCustomers() {
        String customersString = "";
        for (Customer customer : customers) {
            customersString += customer.getLastName() + ", " + customer.getFirstName() + " - SIN: " + customer.getSIN() + "\n";
        }

        return customersString;
    }

    // Read customer data from a file
    public void readFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            // Ensure data can still be read
            String line;
            while ((line = reader.readLine()) != null) {
                // Reading customer info
                String lastName = line;
                String firstName = reader.readLine();
                String sinNum = reader.readLine();
                String emailAddress = reader.readLine();
                String phoneNumber = reader.readLine();

                // Reading and formatting customer birthdate
                int birthYear = Integer.parseInt(reader.readLine());
                int birthMonth = Integer.parseInt(reader.readLine());
                int birthDay = Integer.parseInt(reader.readLine());
                LocalDate birthDate = LocalDate.of(birthYear, birthMonth, birthDay);
                String address = reader.readLine();

                String password = reader.readLine();

                
                // Creating customer based on file info
                Customer customer = new Customer(firstName, lastName, sinNum, emailAddress, phoneNumber, birthDate, address, password);

                // Reading customer account info
                String savingBalanceStr = reader.readLine();
                String chequingBalanceStr = reader.readLine();
                String creditCardBalanceStr = reader.readLine();

                // Ensure accounts exist and add balance to customer accounts
                if (!savingBalanceStr.equalsIgnoreCase("none")) {
                    double savingBalance = Double.parseDouble(savingBalanceStr);
                    customer.openAccount("saving", savingBalance);
                }

                if (!chequingBalanceStr.equalsIgnoreCase("none")) {
                    double chequingBalance = Double.parseDouble(chequingBalanceStr);
                    customer.openAccount("chequing", chequingBalance);
                }

                if (!creditCardBalanceStr.equalsIgnoreCase("none")) {
                    double creditCardBalance = Double.parseDouble(creditCardBalanceStr);
                    customer.openAccount("creditcard", creditCardBalance);
                }

                customers.add(customer);
            }

            reader.close();
        } 

        // Display error message
        catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }

    // Method to write customer data to a file
    public void writeToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            // Output all customer back to file
            for (Customer customer : customers) {
                writer.write(customer.getLastName());
                writer.newLine();
                writer.write(customer.getFirstName());
                writer.newLine();
                writer.write(customer.getSIN());
                writer.newLine();
                writer.write(customer.getEmailString());
                writer.newLine();
                writer.write(customer.getPhoneNumber());
                writer.newLine();

                // Break birthdate back down into writable chunks
                writer.write(String.valueOf(customer.getBirthDate().getYear()));
                writer.newLine();
                writer.write(String.valueOf(customer.getBirthDate().getMonthValue()));
                writer.newLine();
                writer.write(String.valueOf(customer.getBirthDate().getDayOfMonth()));
                writer.newLine();

                writer.write(customer.getAddress());
                writer.newLine();

                writer.write(customer.getPassword());
                writer.newLine();

                if (customer.getSavingAccount() != null) {
                    System.out.println(String.valueOf(customer.getSavingAccount().getBalance()));
                    writer.write(String.valueOf(customer.getSavingAccount().getBalance()));
                } else {
                    writer.write("none");
                }
                writer.newLine();

                if (customer.getChequingAccount() != null) {
                    writer.write(String.valueOf(customer.getChequingAccount().getBalance()));
                } else {
                    writer.write("none");
                }
                writer.newLine();

                if (customer.getCreditCard() != null) {
                    writer.write(String.valueOf(customer.getCreditCard().getBalance()));
                } else {
                    writer.write("none");
                }
                writer.newLine();
            }

            writer.close();
        } 
        
        // Display error message
        catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Testing purposes
    @Override
    public String toString() {
        String returnString = "";

        for(int i = 0; i < customers.size(); i++) {
            returnString += customers.toString() + "\n";
        }

        return returnString;
    }
}
