/*
 * Name: Zayaan Bhanwadia
 * Date: December 22, 2024
 * Title: VP Bank Application
 * Description: Main program of the VP Bank Application
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.awt.event.ActionEvent;

public class App extends JFrame{
    private Bank vpBank;
    private JPanel titlePage, mainPanel, profilePanel, addCustomerPanel, displayCustomersPanel, findProfileMenu;
    private CardLayout cardLayout;
    private Customer selectedCustomer;

    // Constructor creating all GUI
    public App() {
        vpBank = new Bank("src\\bankDetails.txt");
        cardLayout = new CardLayout();
        setLayout(cardLayout);

        // Jframe Pages
        titlePage = createTitlePage();
        mainPanel = createMainMenu();
        profilePanel = createProfileMenu();
        addCustomerPanel = addCustomer();
        displayCustomersPanel = displayCustomerSummary();
        findProfileMenu = findProfile();

        // Add panels to the frame
        add(titlePage, "TitlePage");
        add(mainPanel, "MainMenu");
        add(profilePanel, "ProfileMenu");
        add(addCustomerPanel, "AddCustomer");
        add(displayCustomersPanel, "CustomerSummary");
        add(findProfileMenu, "FindProfileMenu");
        
        // Frame setup
        setTitle("VP Bank Application");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Create Title Page
    private JPanel createTitlePage() {
        
        // Create a panel for the login form
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Title Label
        JLabel titleLabel = new JLabel("VP Bank Application");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // Username Label and Field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(usernameLabel, gbc);

        JTextField usernameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        // Password Label and Field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(passwordLabel, gbc);

        JPasswordField passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        // Sign In Button
        JButton signInButton = new JButton("Sign In");
        signInButton.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(signInButton, gbc);

        // Action listener for the Sign In button
        signInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Validate credentials
                if (validateCredentials(username, password)) {
                    JOptionPane.showMessageDialog(App.this, "Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    // Navigate to the main application
                    
                    returnToMainMenu();
                } else {
                    JOptionPane.showMessageDialog(App.this, "Invalid username or password.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    // Method to validate admin credentials
    private boolean validateCredentials(String username, String password) {
        return vpBank.getAdminUsername().equals(username) && vpBank.getAdminPassword().equals(password);
    }
    
    // Create Main Menu
    private JPanel createMainMenu() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel("VP Bank Application", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton addCustomerButton = new JButton("Add a Customer");
        JButton deleteCustomerButton = new JButton("Delete a Customer");
        JButton displaySummaryButton = new JButton("Display Customer Summary");
        JButton findProfile = new JButton("Find a Profile");
        JButton quitButton = new JButton("Quit");

        buttonPanel.add(addCustomerButton);
        buttonPanel.add(deleteCustomerButton);
        buttonPanel.add(displaySummaryButton);
        buttonPanel.add(findProfile);
        buttonPanel.add(quitButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // Action Listeners
        addCustomerButton.addActionListener(e -> addCustomerShow());
        deleteCustomerButton.addActionListener(e -> deleteCustomer());
        displaySummaryButton.addActionListener(e -> displayCustomers());       
        findProfile.addActionListener(e -> findProfileShow());
        quitButton.addActionListener(e -> quitApplication());

        return panel;
    }

    // Create Profile Menu
    private JPanel createProfileMenu() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel("Profile Menu", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton viewActivityButton = new JButton("View Account Activity");
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton processChequeButton = new JButton("Process Cheque");
        JButton processPurchaseButton = new JButton("Process Purchase");
        JButton processPaymentButton = new JButton("Process Payment for Credit Card");
        JButton transferFundsButton = new JButton("Transfer Funds");
        JButton openAccountButton = new JButton("Open Account / Issue Card");
        JButton cancelAccountButton = new JButton("Cancel Account or Card");
        JButton returnButton = new JButton("Return to Main Menu");

        buttonPanel.add(viewActivityButton);
        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(processChequeButton);
        buttonPanel.add(processPurchaseButton);
        buttonPanel.add(processPaymentButton);
        buttonPanel.add(transferFundsButton);
        buttonPanel.add(openAccountButton);
        buttonPanel.add(cancelAccountButton);
        buttonPanel.add(returnButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // Action Listeners
        viewActivityButton.addActionListener(e -> viewAccountActivity());
        depositButton.addActionListener(e -> depositFunds());
        withdrawButton.addActionListener(e -> withdrawFunds());
        processChequeButton.addActionListener(e -> processCheque());
        processPurchaseButton.addActionListener(e -> processPurchase());
        processPaymentButton.addActionListener(e -> processCreditCardPayment());
        transferFundsButton.addActionListener(e -> transferFunds());
        openAccountButton.addActionListener(e -> openAccount());
        cancelAccountButton.addActionListener(e -> closeAccount());
        returnButton.addActionListener(e -> returnToMainMenu());

        return panel;
    }

    // Create Title Page
    private JPanel addCustomer() {
        
        // Panel for the adding customer form
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Title Label
        JLabel titleLabel = new JLabel("Add A Customer");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 9;
        panel.add(titleLabel, gbc);

        // User details input labels and fields
        JLabel firstnameLabel = new JLabel("First Name:");
        firstnameLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(firstnameLabel, gbc);
        JTextField firstnameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(firstnameField, gbc);

        JLabel lastnameLabel = new JLabel("Last Name:");
        lastnameLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lastnameLabel, gbc);
        JTextField lastnameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(lastnameField, gbc);

        JLabel sinLabel = new JLabel("SIN:");
        sinLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(sinLabel, gbc);
        JTextField sinField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(sinField, gbc);

        JLabel emailLabel = new JLabel("Email Address:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(emailLabel, gbc);
        JTextField emailField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(emailField, gbc);

        JLabel phonenumLabel = new JLabel("Phone Number:");
        phonenumLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(phonenumLabel, gbc);
        JTextField phonenumField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(phonenumField, gbc);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(addressLabel, gbc);
        JTextField addressField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(addressField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 7;
        panel.add(passwordLabel, gbc);
        JPasswordField passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        JLabel birthdayLabel = new JLabel("Birth Date:");
        birthdayLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 8;
        panel.add(birthdayLabel, gbc);
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        JFormattedTextField birthdayTextField = new JFormattedTextField(dateFormat);
        birthdayTextField.setText("2025-01-01"); // Set a default value
        birthdayTextField.setEditable(true); // Make sure it's editable
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL; // Ensure it stretches horizontally
        panel.add(birthdayTextField, gbc);

        // Add customer button
        JButton addCustomerButton = new JButton("Add Customer");
        addCustomerButton.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(addCustomerButton, gbc);

        // Action listener once button is pressed
        addCustomerButton.addActionListener(e -> {
            String firstname = firstnameField.getText();
            String lastname = lastnameField.getText();
            String sin = sinField.getText();
            String email = emailField.getText();
            String phonenum = phonenumField.getText();
            String address = addressField.getText();
            String password = new String(passwordField.getPassword());
            String birthDateString = birthdayTextField.getText();
            birthDateString = birthDateString.trim();

            // validate input
            if (firstname.equals("") || lastname.equals("") || sin.equals("") || address.equals("")) {
                JOptionPane.showMessageDialog(App.this, "Please make sure all fields are filled.");
            }
            else if (!email.contains("@gmail.com")) {
                JOptionPane.showMessageDialog(App.this, "Invalid email.");
            }
            else if (!isNumeric(phonenum) || (phonenum.length() != 10)) {
                JOptionPane.showMessageDialog(App.this, "Invalid phone number.");
            }
            else if (password.length() < 6) {
                JOptionPane.showMessageDialog(App.this, "Password must be more than 6 characters.");
            }
            else {
                try {
                    LocalDate birthDate = LocalDate.parse(birthDateString);
                    vpBank.addCustomer(new Customer(firstname, lastname, sin, email, phonenum, birthDate, address, password)); 
                }
                catch(Exception ex) {
                    System.out.println("Error parsing date");
                }
                returnToMainMenu();
            }
        });
            
        return panel;
    }

    // Used to validate phone number
    public static boolean isNumeric(String str) { 
        try {  
          Double.parseDouble(str);  
          return true;
        } catch(NumberFormatException e){  
          return false;  
        }  
      }
        
    // Delete customer from bank
    private void deleteCustomer() {

        // Get SIN of user
        String sin = JOptionPane.showInputDialog(this, "Enter SIN of the customer to delete:");

        // Check if user exists and delete user
        if (sin != null && !sin.isEmpty() && vpBank.binarySearchBySIN(sin) != null) {
            vpBank.deleteCustomer(sin);
            JOptionPane.showMessageDialog(this, "Customer deleted successfully.");
        }
        else {
            JOptionPane.showMessageDialog(this, "Customer does not exist.");
        }
    }

    // Display all customer names and SINs
    private JPanel displayCustomerSummary() {
        // Sorted customers in 2 different methods
        vpBank.sortCustomersByName();
        String sortedByName = vpBank.displayAllCustomers();
        vpBank.sortCustomersBySIN();
        String sortedbySIN = vpBank.displayAllCustomers();

        // Create a new JPanel 
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10)); 

        // Create the first scroll panel with label
        JPanel panel1 = new JPanel(new BorderLayout());
        JLabel titleLabel1 = new JLabel("Sorted Customers - Name");
        titleLabel1.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel1.setHorizontalAlignment(SwingConstants.CENTER);
        panel1.add(titleLabel1, BorderLayout.NORTH);

        JTextArea textArea1 = new JTextArea(50, 50);
        textArea1.setText(sortedByName);
        textArea1.setEditable(false);  // Non-editable
        textArea1.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane1 = new JScrollPane(textArea1);
        panel1.add(scrollPane1, BorderLayout.CENTER);

        // Create the second scroll panel with label
        JPanel panel2 = new JPanel(new BorderLayout());
        JLabel titleLabel2 = new JLabel("Sorted Customers - SIN");
        titleLabel2.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel2.setHorizontalAlignment(SwingConstants.CENTER);
        panel2.add(titleLabel2, BorderLayout.NORTH);

        JTextArea textArea2 = new JTextArea(50, 50);
        textArea2.setText(sortedbySIN); 
        textArea2.setEditable(false);  // Non-editable
        textArea2.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane2 = new JScrollPane(textArea2);
        panel2.add(scrollPane2, BorderLayout.CENTER);

        // Create a panel to hold the two scrollable panels side by side
        JPanel scrollPanelContainer = new JPanel();
        scrollPanelContainer.setLayout(new GridLayout(1, 2, 10, 0));  // 1 row, 2 columns
        scrollPanelContainer.add(panel1);
        scrollPanelContainer.add(panel2);

        panel.add(scrollPanelContainer, BorderLayout.CENTER);

        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.addActionListener(e -> returnToMainMenu());

        // Return button
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(returnButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);  

        return panel;  // Return the panel        
    }

    private JPanel findProfile() {
        // Create main panel with BorderLayout
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Title
        JLabel titleLabel = new JLabel("Find Customer Profile");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel, BorderLayout.NORTH);

        // Create a container for the two options
        JPanel optionsPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        // Option 1: Find using SIN
        JPanel findBySINPanel = new JPanel(new BorderLayout());
        JLabel sinLabel = new JLabel("Find using SIN:");
        sinLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        sinLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField sinTextField = new JTextField(20); // Sin text field
        sinTextField.setText("123456789");
        JButton findBySINButton = new JButton("Find");

        // Ensure customer exists, find customer and proceed to profile menu
        findBySINButton.addActionListener(e -> {
            if (vpBank.binarySearchBySIN(sinTextField.getText()) != null) {
                selectedCustomer = vpBank.binarySearchBySIN(sinTextField.getText());
                showProfileMenu();
            }
            else {
                JOptionPane.showMessageDialog(this, "Customer does not exist.");
            }
        });

        JPanel sinInputPanel = new JPanel();
        sinInputPanel.add(sinTextField);
        sinInputPanel.add(findBySINButton);

        findBySINPanel.add(sinLabel, BorderLayout.NORTH);
        findBySINPanel.add(sinInputPanel, BorderLayout.CENTER);

        // Option 2: Find using Name
        JPanel findByNamePanel = new JPanel(new BorderLayout());
        JLabel nameLabel = new JLabel("Find using Name:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        nameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField nameTextField1 = new JTextField(20); // First name text field
        nameTextField1.setText("Firstname");
        JTextField nameTextField2 = new JTextField(20); // Last name text field
        nameTextField2.setText("Lastname");
        JButton findByNameButton = new JButton("Find");

        // Ensure customer exists, find customer and proceed to profile menu
        findByNameButton.addActionListener(e -> {
            if (vpBank.binarySearchByName(nameTextField1.getText(), nameTextField2.getText()) != null) {
                selectedCustomer = vpBank.binarySearchByName(nameTextField1.getText(), nameTextField2.getText());
                showProfileMenu();
            }
            else {
                JOptionPane.showMessageDialog(this, "Customer does not exist.");
            }
        }); 

        JPanel nameInputPanel = new JPanel();
        nameInputPanel.add(nameTextField1);
        nameInputPanel.add(nameTextField2);
        nameInputPanel.add(findByNameButton);
        findByNamePanel.add(nameLabel, BorderLayout.NORTH);
        findByNamePanel.add(nameInputPanel, BorderLayout.CENTER);

        // Add both options to the options panel
        optionsPanel.add(findBySINPanel);
        optionsPanel.add(findByNamePanel);
        panel.add(optionsPanel, BorderLayout.CENTER);

        // Return to Main Menu Button
        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.addActionListener(e -> returnToMainMenu());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(returnButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;    
    }

    // Write info to file and quit application
    private void quitApplication() {
        vpBank.writeToFile("src\\bankDetails.txt");
        JOptionPane.showMessageDialog(this, "Application data saved. Exiting...");
        System.exit(0);
    }

    // Getting users opened accounts
    private String selectAccountsAvailable() {
        String[] availableAccounts = new String[3];

        // Check if accounts exist
        if (selectedCustomer.getChequingAccount() != null) {
            availableAccounts[0] = "Chequing";
        }
        if (selectedCustomer.getSavingAccount() != null) {
            availableAccounts[1] = "Saving";
        }
        if (selectedCustomer.getCreditCard() != null) {
            availableAccounts[2] = "CreditCard";
        }

        // Filter out null values
        availableAccounts = Arrays.stream(availableAccounts).filter(account -> account != null).toArray(String[]::new);

        // Check if the user has any accounts
        if (availableAccounts.length == 0) {
            JOptionPane.showMessageDialog(this, "You have no accounts available.");
            return null;
        }

        // Prompt the user to choose an account
        String selectedAccount = (String) JOptionPane.showInputDialog(
                this,
                "Choose an account:",
                "Select Account",
                JOptionPane.QUESTION_MESSAGE,
                null,
                availableAccounts,
                availableAccounts[0]
        );

        // No account is selected
        if (selectedAccount == null) {
            JOptionPane.showMessageDialog(this, "No account selected. Operation cancelled.");
            return null;
        }

        return selectedAccount;
    }

    // Getting users unopened accounts
    private String selectAccountsUnavailable() {
        String[] unopenedAccounts = new String[3];

        // Checking if user doesnt have account
        if (selectedCustomer.getChequingAccount() == null) {
            unopenedAccounts[0] = "Chequing";
        }
        if (selectedCustomer.getSavingAccount() == null) {
            unopenedAccounts[1] = "Saving";
        }
        if (selectedCustomer.getCreditCard() == null) {
            unopenedAccounts[2] = "CreditCard";
        }
    
        // Filter out null values
        unopenedAccounts = Arrays.stream(unopenedAccounts).filter(account -> account != null).toArray(String[]::new);
    
        // All possible account are open
        if (unopenedAccounts.length == 0) {
            JOptionPane.showMessageDialog(this, "You have already opened all available accounts.");
            return null;
        }
    
        // Prompt the user to choose an unopened account
        String selectedAccount = (String) JOptionPane.showInputDialog(
                this,
                "Choose an account to open:",
                "Select Unopened Account",
                JOptionPane.QUESTION_MESSAGE,
                null,
                unopenedAccounts,
                unopenedAccounts[0]
        );
    
        // No account is selected
        if (selectedAccount == null) {
            JOptionPane.showMessageDialog(this, "No account selected. Operation cancelled.");
            return null;
        }
    
        return selectedAccount;
    }

    // Profile menu methods

    private void openAccount() {
        String account = selectAccountsUnavailable();
        if (account == null) return; // Cancel if no account is selected

        // Ensure legal age for credit card
        if (account == "CreditCard" && !selectedCustomer.isOver18()) {
            JOptionPane.showMessageDialog(this, "Customer cannot open a credit card.");
        }
        else {
            String balanceStr = JOptionPane.showInputDialog(this, "Enter the initial deposit for the new account:");
            try {
                double initialBalance = Double.parseDouble(balanceStr);
                selectedCustomer.openAccount(account, initialBalance);
                JOptionPane.showMessageDialog(this, account + " account opened successfully with a balance of: " + initialBalance);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount. Account opening cancelled.");
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }

    }

    private void closeAccount() {
        String account = selectAccountsAvailable();
        if (account == null) return; // Cancel if no account is selected
    
        try {

            // Ensure credit card balance is paid
            if (account.equals("CreditCard") && selectedCustomer.getCreditCard().getBalance() != 0) {
                JOptionPane.showMessageDialog(this, "Customer must withdraw all funds or pay off all card payments.");
            }

            // Prevent closing an account with funds
            else if (selectedCustomer.getAccount(account).getBalance() != 0) {
                JOptionPane.showMessageDialog(this, "Account balance must be 0 to close.");
            }
            else {
                selectedCustomer.cancelAccount(account);
                JOptionPane.showMessageDialog(this, account + " account closed successfully.");
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // Needs updating
    private void viewAccountActivity() {
        String account = selectAccountsAvailable();
        if (account == null) return; // Cancel if no account is selected
    
        try {
            String transactions = selectedCustomer.getAccount(account).viewTransactions(); // Returns a String of the last 5 transactions
            JOptionPane.showMessageDialog(this, "<html>" + transactions);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }    
    
    private void depositFunds() {
        String account = selectAccountsAvailable();
        if (account == null) return; // Cancel if no account is selected or exists
    
        String amountStr = JOptionPane.showInputDialog(this, "Enter the amount to deposit:");
        try {
            double amount = Double.parseDouble(amountStr);
            selectedCustomer.getAccount(account).deposit(amount);;
            JOptionPane.showMessageDialog(this, "Deposit successful! New balance: " + selectedCustomer.getAccount(account).getBalance());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount.");
        }
    }
    
    private void withdrawFunds() {
        String account = selectAccountsAvailable();
        if (account == null) return; // Cancel if no account is selected or exists
    
        String amountStr = JOptionPane.showInputDialog(this, "Enter the amount to withdraw:");

            try {

                // Ensure withdrawal amount is less than account balance
                if (selectedCustomer.getAccount(account).getBalance() > Double.parseDouble(amountStr)) {
                    double amount = Double.parseDouble(amountStr);
                    selectedCustomer.getAccount(account).withdraw(amount);;
                    JOptionPane.showMessageDialog(this, "Withdrawal successful! New balance: " + selectedCustomer.getAccount(account).getBalance());
                }
                else {
                    JOptionPane.showMessageDialog(this, "Insufficient account balance.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
    }
    
    private void processCheque() {
        // Ensure user has a chequing account
        if(selectedCustomer.getChequingAccount() != null) {

            // Get cheque info a process cheque
            String chequeStr = JOptionPane.showInputDialog(this, "Enter the cheque amount to process:");
            try {
                double amount = Double.parseDouble(chequeStr);
                selectedCustomer.getChequingAccount().processCheque(amount);
                JOptionPane.showMessageDialog(this, "Cheque processed successfully! New balance: " + selectedCustomer.getChequingAccount().getBalance());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        }
        else {
            JOptionPane.showMessageDialog(this, "Customer does not have a chequing account.");
        }
    }
    
    private void processPurchase() {
        // Ensure customer has a credit card
        if(selectedCustomer.getCreditCard() != null) {

            // Get purchase info and conduct purchase
            String purchaseStr = JOptionPane.showInputDialog(this, "Enter the purchase amount:");
            try {
                double amount = Double.parseDouble(purchaseStr);
                selectedCustomer.getCreditCard().processPurchase(amount);
                JOptionPane.showMessageDialog(this, "Purchase processed successfully! New balance: " + selectedCustomer.getCreditCard().getBalance());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        }
        else {
            JOptionPane.showMessageDialog(this, "Customer does not have a credit card.");
        }
    }
    
    private void processCreditCardPayment() {
        // Ensure customer has a credit card
        if (selectedCustomer.getCreditCard() != null) {
    
            // Get payment info a process payment
            String paymentStr = JOptionPane.showInputDialog(this, "Enter the payment amount:");
            try {
                double amount = Double.parseDouble(paymentStr);
                selectedCustomer.getCreditCard().processPayment(amount);
                JOptionPane.showMessageDialog(this, "Payment processed successfully! Remaining credit: " + selectedCustomer.getCreditCard().getBalance());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        }
        else {
            JOptionPane.showMessageDialog(this, "Customer does not have a credit card.");
        }
    }
    
    private void transferFunds() {
        String sourceAccount = selectAccountsAvailable();
        if (sourceAccount == null) return; // Cancel if no account is selected
    
        String targetAccount = selectAccountsAvailable();
        if (targetAccount == null) return; // Cancel if no account is selected

        // Ensure both accounts are different
        if (targetAccount.equals(sourceAccount)) {
            JOptionPane.showMessageDialog(this, "Source and Target accounts cannot be the same.");
        }
        else {
            // Get transfer info and conduct transfer
            String amountStr = JOptionPane.showInputDialog(this, "Enter the amount to transfer:");
            try {
                if (Double.parseDouble(amountStr) <= selectedCustomer.getAccount(sourceAccount).getBalance()) {
                    // Conduct transfer
                    double amount = Double.parseDouble(amountStr);
                    selectedCustomer.getAccount(sourceAccount).transfer(selectedCustomer.getAccount(targetAccount), amount);
                    JOptionPane.showMessageDialog(this, "Transfer successful.");
                }
                else {
                    JOptionPane.showMessageDialog(this, "Insufficient funds in source account.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    // Switching Jframe methods
    private void returnToMainMenu() {
        cardLayout.show(getContentPane(), "MainMenu");
    }

    private void addCustomerShow() {
        cardLayout.show(getContentPane(), "AddCustomer");
    }

    private void displayCustomers() {
        cardLayout.show(getContentPane(), "CustomerSummary");
    }

    private void findProfileShow() {
        cardLayout.show(getContentPane(), "FindProfileMenu");
    }

    private void showProfileMenu() {
        cardLayout.show(getContentPane(), "ProfileMenu");
    }

    // Main Method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::new);
    }
}

