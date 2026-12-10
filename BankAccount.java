package banking;

public class BankAccount {
    
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

     public BankAccount() {
        accountNumber = "DEFAULT001";
        accountHolder = "Default Account";
        accountType = "Savings";
        balance = 0.0;
    }

    public BankAccount(String accountNumber, String accountHolder, String accountType, double balance) { 
       
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0.0;
            System.out.println("Invalid initial balance.");
        }
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }
    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null &&
            !accountNumber.trim().isEmpty()) {

            this.accountNumber = accountNumber;
        } else {
            System.out.println("Account number cannot be empty.");
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null &&
            !accountHolder.trim().isEmpty()) {

            this.accountHolder = accountHolder;
        } else {
            System.out.println("Account holder cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {

            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type.");
        }
    }
     public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;

            System.out.println("Deposit successful.");
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Deposit must be positive.");
        }
    }
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;

            System.out.println("Withdrawal successful.");
            System.out.println("Amount withdrawn: " + amount);
        }
    }
    public void displayAccountDetails() {

        System.out.println("\n----- ACCOUNT DETAILS -----");

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Available Balance: Ksh " + balance);

        System.out.println("---------------------------");
    }
    
    }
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

    
