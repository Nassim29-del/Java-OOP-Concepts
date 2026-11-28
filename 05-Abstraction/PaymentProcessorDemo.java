/**
 * The abstract base type for every payment processor in this example.
 *
 * <p>An abstract class can mix two kinds of methods:</p>
 * <ul>
 *   <li>an <strong>abstract</strong> method, {@link #process(double)}, that
 *       each subclass must write in its own way;</li>
 *   <li>a <strong>finished</strong> method, {@link #receipt(double)}, that
 *       every subclass inherits and shares.</li>
 * </ul>
 *
 * <p>Because the class is abstract, you can't write
 * {@code new PaymentProcessor()}: you always create a specific processor.</p>
 *
 * @see StripeProcessor
 * @see PayPalProcessor
 */
abstract class PaymentProcessor {

    /** Constructor for subclasses only. */
    protected PaymentProcessor() {
    }

    /**
     * Processes a payment. Each payment provider does this differently.
     *
     * @param amount the amount to process, in dollars
     * @return a message describing the payment
     */
    public abstract String process(double amount);

    /**
     * Builds a receipt for a payment. This method is shared by every
     * subclass. It names the actual processor class at runtime, so the
     * same code produces the right name for Stripe and for PayPal.
     *
     * @param amount the amount that was processed, in dollars
     * @return a receipt line naming the processor that was used
     */
    public String receipt(double amount) {
        return "Receipt: $" + amount + " processed via "
                + getClass().getSimpleName();
    }
}

/**
 * Processes payments through Stripe.
 */
class StripeProcessor extends PaymentProcessor {

    /** Creates a Stripe processor. */
    public StripeProcessor() {
    }

    /**
     * Processes the payment through Stripe.
     *
     * @param amount the amount to process, in dollars
     * @return a message saying the payment is going through Stripe
     */
    @Override
    public String process(double amount) {
        return "Processing $" + amount + " through Stripe...";
    }
}

/**
 * Processes payments through PayPal.
 */
class PayPalProcessor extends PaymentProcessor {

    /** Creates a PayPal processor. */
    public PayPalProcessor() {
    }

    /**
     * Processes the payment through PayPal.
     *
     * @param amount the amount to process, in dollars
     * @return a message saying the payment is going through PayPal
     */
    @Override
    public String process(double amount) {
        return "Processing $" + amount + " through PayPal...";
    }
}

/**
 * Demonstrates an abstract class with {@link PaymentProcessor}.
 *
 * <p>Both processors are stored as {@code PaymentProcessor}. Each one runs
 * its own {@code process()} method, and both share the same inherited
 * {@code receipt()} method.</p>
 *
 * <p>Compile and run:</p>
 * <pre>
 * javac PaymentProcessorDemo.java
 * java PaymentProcessorDemo
 * </pre>
 */
public class PaymentProcessorDemo {

    /** Not meant to be instantiated: this class only holds {@link #main(String[])}. */
    private PaymentProcessorDemo() {
    }

    /**
     * Processes a $100 payment with each processor and prints its receipt.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        PaymentProcessor[] processors = { new StripeProcessor(), new PayPalProcessor() };
        for (PaymentProcessor p : processors) {
            System.out.println(p.process(100));
            System.out.println(p.receipt(100));
        }
        // new PaymentProcessor();  // won't compile: abstract class.
    }
}