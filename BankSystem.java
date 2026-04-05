// Interface — contract for all accounts
interface Transactable {
    void deposit(double amount);
    void withdraw(double amount);
}

// Abstract class — base for all accounts
abstract class Account implements Transactable {

    private String accountNumber;
    private String holderName;
    private double balance;

    Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getHolderName()    { return holderName; }
    public double getBalance()       { return balance; }

    // Setter with validation
    protected void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    // Common method — same for all accounts
    public void showDetails() {
        System.out.println("====================");
        System.out.println("Account : " + accountNumber);
        System.out.println("Holder  : " + holderName);
        System.out.println("Balance : ₹" + balance);
        System.out.println("Type    : " + getAccountType());
        System.out.println("====================");
    }

    // Abstract — each account type defines this
    abstract String getAccountType();
}

// Savings Account
class SavingsAccount extends Account {

    private double interestRate;

    SavingsAccount(String accountNumber, String holderName,
                   double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    // Polymorphism — SavingsAccount's own deposit
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("✅ Deposited ₹" + amount + " to Savings Account");
        } else {
            System.out.println("❌ Invalid deposit amount!");
        }
    }

    // Polymorphism — SavingsAccount's own withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
        } else if (amount > getBalance()) {
            System.out.println("❌ Insufficient balance!");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("✅ Withdrawn ₹" + amount + " from Savings Account");
        }
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        setBalance(getBalance() + interest);
        System.out.println("✅ Interest of ₹" + interest + 
                           " added at " + interestRate + "%");
    }

    String getAccountType() { return "Savings Account"; }
}

// Current Account
class CurrentAccount extends Account {

    private double overdraftLimit;

    CurrentAccount(String accountNumber, String holderName,
                   double balance, double overdraftLimit) {
        super(accountNumber, holderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // Polymorphism — CurrentAccount's own deposit
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("✅ Deposited ₹" + amount + 
                               " to Current Account");
        } else {
            System.out.println("❌ Invalid deposit amount!");
        }
    }

    // Polymorphism — CurrentAccount allows overdraft!
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
        } else if (amount > getBalance() + overdraftLimit) {
            System.out.println("❌ Overdraft limit exceeded!");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("✅ Withdrawn ₹" + amount + 
                               " from Current Account");
        }
    }

    String getAccountType() { return "Current Account"; }
}

// Main class
public class BankSystem {

    public static void main(String[] args) {

        System.out.println("🏦 Welcome to Ritika's Bank!");
        System.out.println();

        // Create Savings Account
        SavingsAccount savings = new SavingsAccount(
            "SB001", "Ritika Sinha", 10000, 4.5
        );

        savings.showDetails();
        savings.deposit(5000);
        savings.withdraw(2000);
        savings.addInterest();
        savings.withdraw(99999); // test insufficient balance
        savings.showDetails();

        System.out.println();

        // Create Current Account
        CurrentAccount current = new CurrentAccount(
            "CA001", "Ritika's Business", 5000, 10000
        );

        current.showDetails();
        current.deposit(3000);
        current.withdraw(12000); // uses overdraft!
        current.withdraw(99999); // test overdraft limit
        current.showDetails();
    }
}