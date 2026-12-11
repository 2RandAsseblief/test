package banking;

public class Main {
       public static void main(String[] args) throws Exception {
        // Object created with parametzrized constructor
        BankAccount firstAccountObject = new BankAccount(1, "Person 1", "Savings", 0.50);

        // Second object created with a parametrized constructor.
        BankAccount secondAccountObject = new BankAccount(2, "Person 2", "Current", 0);

        // Access of information using getters
        System.out.println("firstAccountObject's accountNumber: " + firstAccountObject.getAccountNumber());
        System.out.println("secondAccountObjects's accountHolder: " + secondAccountObject.getAccountHolder());
        System.out.println("firstAccountObject's accountType: " + secondAccountObject.getAccountType());
        System.out.println("secondAccountObjects's balance: " + secondAccountObject.getAccountBalance());
       }
}
