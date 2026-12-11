package banking;

public class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // default Constructor method
    BankAccount() {};

    // Constructor method
    BankAccount(int accountNumber, String accountHolder, String accountType, double balance) {
        // Validation syntax for accountNumber
        if (accountNumber < 0) {
            System.out.println("Account number cannot be less than zero.");
            return;
        } else {
            this.accountNumber = accountNumber;
        }

        // Validation syntax for accountHolder
        if (accountHolder == null || accountHolder.isEmpty()) {
            System.out.println("Account holder cannot be empty.");
            return;
        } else {
            this.accountHolder = accountHolder;
        }

        // Validation syntax for balance
        if (balance < 0) {
            System.out.println("Balance must be greater than zero.");
            return;
        } else {
            this.balance = balance;
        }

        this.accountType = accountType;
    }

    // Getter methods
    int getAccountNumber() {
        return accountNumber;
    }

    String getAccountHolder() {
        return accountHolder;
    }

    String getAccountType() {
        return accountType;
    }

    double getAccountBalance() {
        return balance;
    }
    
    // Setter methods
    void setAccountHolder(String newAccountHolder) {
       this.accountHolder = newAccountHolder;
    }

    void setAccountType(String newAccountType) {
        this.accountType = newAccountType;
    }

    // Other methods
    void deposit(double depositAmount) {
        if (depositAmount > 0) {
            this.balance = this.balance + depositAmount;
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    void withdraw(double withdrawalAmount) {

        if (withdrawalAmount < 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        } else if (withdrawalAmount > getAccountBalance()) {
            System.out.println("Your withdrawal amount exceeds your balance.");
            return;
        } else {
            this.balance = this.balance - withdrawalAmount;
        }
    }

    void displayAccountDetails() {
        System.out.println("Account number: " + this.accountNumber);
        System.out.println("Account holder: " + this.accountHolder);
        System.out.println("Account type: " + this.accountType);
        System.out.println("Balance: " + this.balance);
    }

}