package 01-Classes-and-Objects;

/**
 * Represents a simple bank account with basic banking operations.
 * <p>
 * A BankAccount has an owner, a balance, and belongs to a bank.
 * It supports deposits, withdrawals, and provides a readable
 * string representation of the account.
 * </p>
 * Date: 12 September 2025
 * @author Nasim Bidel
 * @version 1.0
 */

public class BankAccount {

    /**The name of the bank shared by all bank accounts. */
    static String bankName = "CIBC";

    /** The name of the account owner */
    private String owner;

    /** The current account balance */
    private double balance;

    /**
     * Constrcucts a new BookAccount with the specified owner and intial balance
     * 
     * @param owner owner the name of the account owner
     * @param balance  balance the intial account balnace 
     */
    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    /**
     * Deposits money into the account
     * 
     * @param amount the amount to deposit
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive");
            return;
        }
        balance += amount;
    }

    /**
     * Withdraws money from the account if sufficient funds are availabale.
     * 
     * @param amount the amount to withdraw
     */

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
    }

    /**
     * Returns a String respresentation of the bank account.
     * @return a string containing the owner's name, bank name, and balance
     */
    @Override
    public String toString() {
        return owner + "'s account at " + bankName + ": $" + balance;
    }
}

/**
 * Demonstrates the use of the BankAccount class.
 *
 * Creates a bank account, performs deposits and withdrawals,
 * and prints the final account information.
 *
 * @author Nasim Bidel
 * @version 1.0
 */
 class Main {
    /**
     * The entry point of the program.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Alice", 100);
        account.deposit(50);
        account.withdraw(30);
        account.withdraw(500);
        System.out.println(account);
    }
}