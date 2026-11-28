// Encapsulation - example 2: a BankAccount that protects its balance.
// The balance is private, so outside code can't set it to anything it likes.
// All changes go through deposit / withdraw, which enforce the rules.
// There is a getter but NO setter, so balance is effectively read-only.

class BankAccount {
    private String owner;
    private double balance;   // private: cannot be poked from outside

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    // Read-only: getter but no setter, so no one can overwrite the balance.
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds.");
        }
        balance -= amount;
    }
}

public class BankAccountDemo {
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
