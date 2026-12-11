package banking;

public class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private String accountType;
    private float balance;

    // Constructor method
    BankAccount(int accountNumber, String accountHolder, String accountType, float balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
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

    float getAccountBalance() {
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
    void deposit(float depositAmount) {
        this.balance = this.balance + depositAmount;
    }

    void withdrawal(float withdrawalAmount) {
        this.balance = this.balance - withdrawalAmount;
    }

    void displayAccountDetails() {
        System.out.println("Account number:" + this.accountNumber);
        System.out.println("Account holder: " + this.accountHolder);
        System.out.println("Account type: " + this.accountType);
        System.out.println("Balance: " + this.balance);
    }

}