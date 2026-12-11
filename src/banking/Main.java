package banking;

public class Main {
    final static String dividerString = "---------------";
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

        // Modifying attributes using setter methods
        System.out.println(dividerString);
        System.out.println("Changing firstAccountObject's accountType from Savings to Current account.");
        System.out.println("Before:");
        firstAccountObject.displayAccountDetails();
        System.out.println(dividerString);
        System.out.println("After:");
        firstAccountObject.setAccountType("Current");
        firstAccountObject.displayAccountDetails();
        System.out.println(dividerString);

        System.out.println("Changing secondAccountObject's accountHolder");
        System.out.println("Before:");
        secondAccountObject.displayAccountDetails();
        System.out.println(dividerString);
        System.out.println("After:");
        secondAccountObject.setAccountHolder("NewAccountHolder");
        secondAccountObject.displayAccountDetails();
        System.out.println(dividerString);

        // Depositing money
        System.out.println("Depositing money into secondAccountObject: ");
        System.out.println("Before:");
        secondAccountObject.displayAccountDetails();

        secondAccountObject.deposit(1024.12);
        System.out.println(dividerString);

        System.out.println("After:");
        secondAccountObject.displayAccountDetails();

        // Withdrawing money
        System.out.println(dividerString);
        System.out.println("Depositing money (25 cents) from firstAccountObject's account: ");
        System.out.println("Before:");
        firstAccountObject.displayAccountDetails();

        firstAccountObject.withdraw(0.25);
        System.out.println(dividerString);

        System.out.println("After:");
        firstAccountObject.displayAccountDetails();

        // Handling invalid transactions
        System.out.println(dividerString);

        System.out.println("Attempting to withdraw 10000 when firstAccountObject only has 0.25 in balance:");
        firstAccountObject.withdraw(10000);

        System.out.println("Attempting to deposit -10000 into secondAccountObject's account:");
        secondAccountObject.deposit(-10000.01);
        
        System.out.println("Attempting to withdraw -10000 into secondAccountObject's account:");
        secondAccountObject.withdraw(-10000.01);

       }
}
