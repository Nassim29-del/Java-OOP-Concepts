/**
 * Something that can be used to pay for an order.
 *
 * <p>This interface is a contract: it says <em>what</em> a payment method
 * can do, not <em>how</em>. Any class that implements it promises to
 * provide {@link #pay(double)}, so checkout code can accept any payment
 * method without knowing which one it is.</p>
 *
 * @see CreditCard
 * @see PayPal
 * @see Cash
 */
interface Payable {

    /**
     * Pays the given amount using this payment method.
     *
     * @param amount the amount to pay, in dollars
     * @return a message describing the payment
     */
    String pay(double amount);
}

/**
 * Pays by credit card. Only the last four digits are ever shown.
 */
class CreditCard implements Payable {

    /** The full card number. Private, so it is never exposed outside this class. */
    private String number;

    /**
     * Creates a credit card payment method.
     *
     * @param number the card number; must have at least four digits
     */
    public CreditCard(String number) {
        this.number = number;
    }

    /**
     * Charges the card.
     *
     * @param amount the amount to charge, in dollars
     * @return a message with the amount and the last four digits of the card
     */
    @Override
    public String pay(double amount) {
        String last4 = number.substring(number.length() - 4);
        return String.format("Charged $%.2f to card ending in %s", amount, last4);
    }
}

/**
 * Pays through a PayPal account.
 */
class PayPal implements Payable {

    /** The email address linked to the PayPal account. */
    private String email;

    /**
     * Creates a PayPal payment method.
     *
     * @param email the email address of the PayPal account
     */
    public PayPal(String email) {
        this.email = email;
    }

    /**
     * Pays with the PayPal account.
     *
     * @param amount the amount to pay, in dollars
     * @return a message with the amount and the account's email address
     */
    @Override
    public String pay(double amount) {
        return String.format("Paid $%.2f via PayPal (%s)", amount, email);
    }
}

/**
 * Pays in cash. It needs no account details.
 */
class Cash implements Payable {

    /** Creates a cash payment method. */
    public Cash() {
    }

    /**
     * Accepts a cash payment.
     *
     * @param amount the amount received, in dollars
     * @return a message with the amount received
     */
    @Override
    public String pay(double amount) {
        return String.format("Received $%.2f in cash", amount);
    }
}

/**
 * Demonstrates programming to an interface with {@link Payable}.
 *
 * <p>{@link #checkout(Payable, double)} only knows about the
 * {@code Payable} interface. It works the same way with a
 * {@link CreditCard}, {@link PayPal} or {@link Cash}, and it would work
 * with a new payment method added later, without any changes.</p>
 *
 * <p>Compile and run:</p>
 * <pre>
 * javac PaymentsDemo.java
 * java PaymentsDemo
 * </pre>
 */
public class PaymentsDemo {

    /** Not meant to be instantiated: this class only holds static methods. */
    private PaymentsDemo() {
    }

    /**
     * Pays for an order and prints the result.
     *
     * @param method the payment method to use; any {@link Payable} works
     * @param amount the amount to pay, in dollars
     */
    static void checkout(Payable method, double amount) {
        System.out.println(method.pay(amount));
    }

    /**
     * Runs a checkout with each of the three payment methods.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        checkout(new CreditCard("1234567812345678"), 50);
        checkout(new PayPal("me@example.com"), 75);
        checkout(new Cash(), 20);
    }
}