/**
 * Encapsulation, example 2: a bank account that protects its balance.
 *
 * <p>The balance is {@code private}, so code outside the class can't set it
 * to any value it likes. Every change goes through {@link #deposit(double)}
 * or {@link #withdraw(double)}, which enforce the rules. There is a getter
 * but <strong>no setter</strong>, so the balance is effectively read-only.</p>
 *
 * @see BankAccountDemo
 */
class BankAccount {

    /** The name of the person who owns this account. */
    private String owner;

    /** The current balance in dollars. Private, so it can't be changed from outside. */
    private double balance;

    /**
     * Creates an account for the given owner with a starting balance.
     *
     * @param owner   the name of the account owner
     * @param balance the opening balance in dollars
     */
    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    /**
     * Returns the name of the account owner.
     *
     * @return the owner's name
     */
    public String getOwner() {
        return owner;
    }

    /**
     * Returns the current balance.
     *
     * <p>This is read-only access: there is no matching setter, so the
     * balance can only change through {@link #deposit(double)} and
     * {@link #withdraw(double)}.</p>
     *
     * @return the current balance in dollars
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Adds money to the account.
     *
     * @param amount the amount to add, in dollars; must be greater than zero
     * @throws IllegalArgumentException if {@code amount} is zero or negative
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    /**
     * Takes money out of the account.
     *
     * @param amount the amount to withdraw, in dollars; must not be more
     *               than the current balance
     * @throws IllegalArgumentException if {@code amount} is greater than
     *                                  the current balance
     */
    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds.");
        }
        balance -= amount;
    }
}

/**
 * Runs the {@link BankAccount} example.
 *
 * <p>It opens an account, makes a deposit and a withdrawal, prints the
 * balance, and then shows a withdrawal that is rejected because there
 * isn't enough money.</p>
 *
 * <p>Compile and run:</p>
 * <pre>
 * javac BankAccountDemo.java
 * java BankAccountDemo
 * </pre>
 */
public class BankAccountDemo {

    /** Not meant to be instantiated: this class only holds {@link #main(String[])}. */
    private BankAccountDemo() {
    }

    /**
     * Entry point of the demo.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Bob", 100);
        account.deposit(50);
        account.withdraw(30);
        System.out.printf("%s's balance: $%.1f%n",
                account.getOwner(), account.getBalance());

        try {
            account.withdraw(1000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}