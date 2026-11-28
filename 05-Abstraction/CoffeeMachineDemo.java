/**
 * A coffee machine that hides how coffee is made.
 *
 * <p>This is abstraction: the caller only needs {@link #makeCoffee()}.
 * The individual steps (grinding, heating water, brewing) are
 * {@code private}, so they can't be called out of order from outside,
 * and they can change without affecting any code that uses the machine.</p>
 */
class CoffeeMachine {

    /** Coffee beans left, in grams. */
    private int beans;

    /** Water left, in millilitres. */
    private int water;

    /**
     * Creates a machine with the given supplies.
     *
     * @param beans the starting amount of beans, in grams
     * @param water the starting amount of water, in millilitres
     */
    public CoffeeMachine(int beans, int water) {
        this.beans = beans;
        this.water = water;
    }

    /** Grinds one cup's worth of beans (10 g). */
    private void grind() {
        beans -= 10;
    }

    /** Heats one cup's worth of water (200 ml). */
    private void heatWater() {
        water -= 200;
    }

    /** Finishes the coffee. */
    private String brew() {
        return "Coffee ready!";
    }

    /**
     * Makes one cup of coffee. This is the only method a caller needs:
     * it runs the hidden steps in the right order.
     *
     * <p>One cup uses 10 g of beans and 200 ml of water. If there isn't
     * enough of either, no coffee is made and nothing is used up.</p>
     *
     * @return {@code "Coffee ready!"}, or a message asking for a refill
     *         if supplies are too low
     */
    public String makeCoffee() {
        if (beans < 10 || water < 200) {
            return "Please refill beans/water.";
        }
        grind();
        heatWater();
        return brew();
    }

    /**
     * Returns how many beans are left.
     *
     * @return the beans left, in grams
     */
    public int getBeans() {
        return beans;
    }

    /**
     * Returns how much water is left.
     *
     * @return the water left, in millilitres
     */
    public int getWater() {
        return water;
    }
}

/**
 * Runs the {@link CoffeeMachine} example.
 *
 * <p>It makes one cup of coffee, then prints how much of each supply is left.</p>
 *
 * <p>Compile and run:</p>
 * <pre>
 * javac CoffeeMachineDemo.java
 * java CoffeeMachineDemo
 * </pre>
 */
public class CoffeeMachineDemo {

    /** Not meant to be instantiated: this class only holds {@link #main(String[])}. */
    private CoffeeMachineDemo() {
    }

    /**
     * Makes a cup of coffee and prints the remaining supplies.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine(100, 1000);
        System.out.println(machine.makeCoffee());  // caller only needs this
        System.out.printf("Beans left: %d, Water left: %dml%n",
                machine.getBeans(), machine.getWater());
    }
}