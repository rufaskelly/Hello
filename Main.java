package banking;

public class Main {
        public static void main(String[] args) {

    BankAccount account1 = new BankAccount( "ACC001", "Kelly Mbugua", "Savings", 35000);
    BankAccount account2 = new BankAccount( "ACC002", "Samson Karanja", "Current", 25000);
    
    BankAccount account3 = new BankAccount();

        System.out.println("FIRST ACCOUNT");
        account1.displayAccountDetails();

        System.out.println("\nSECOND ACCOUNT");
        account2.displayAccountDetails();

        System.out.println("\nACCESSING ACCOUNT INFORMATION");

        System.out.println("Account Holder: " +
            account1.getAccountHolder());

        System.out.println("Account Number: " +
            account1.getAccountNumber());

        System.out.println("Balance: Ksh " +
            account1.getBalance());

        System.out.println("\nUPDATING ACCOUNT INFORMATION");

        account1.setAccountHolder("Kelly Mbugua");
        account1.setAccountType("Current");

        System.out.println("\nDEPOSIT TRANSACTIONS");

        account1.deposit(35000);
        account2.deposit(3000);

        System.out.println("\nWITHDRAWAL TRANSACTIONS");

        account1.withdraw(2000);
        account2.withdraw(5000);

        System.out.println("\nTESTING INVALID TRANSACTIONS");

        account1.deposit(-1000);
        account1.withdraw(-500);

        account2.withdraw(50000);

        System.out.println("\nUPDATED ACCOUNT DETAILS");

        account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();

    }
}
