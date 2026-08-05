/**
 * Represents a temperature stored in degrees Celsius.
 * <p>
 * The temperature can be retrieved in both Celsius and Fahrenheit.
 * The setter validates that the temperature cannot be below
 * absolute zero (-273.15°C).
 */
class Temperature {

    /** The temperature in degrees Celsius. */
    private double celsius;

    /**
     * Constructs a Temperature object with the specified Celsius value.
     *
     * @param celsius the initial temperature in degrees Celsius
     */
    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    /**
     * Returns the temperature in degrees Celsius.
     *
     * @return the temperature in degrees Celsius
     */
    public double getCelsius() {
        return celsius;
    }

    /**
     * Sets the temperature in degrees Celsius.
     *
     * @param celsius the new temperature in degrees Celsius
     * @throws IllegalArgumentException if the temperature is below
     *                                  absolute zero (-273.15°C)
     */
    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("Below absolute zero is impossible.");
        }
        this.celsius = celsius;
    }

    /**
     * Returns the temperature converted to degrees Fahrenheit.
     *
     * @return the temperature in degrees Fahrenheit
     */
    public double getFahrenheit() {
        return celsius * 9 / 5 + 32;
    }
}

/**
 * Demonstrates the Temperature class.
 * <p>
 * Creates a Temperature object, displays temperatures in Celsius
 * and Fahrenheit, updates the temperature, and demonstrates
 * exception handling when an invalid temperature is provided.
 */
public class TemperatureDemo {

    /**
     * The main entry point of the program.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Temperature tp = new Temperature(25);

        System.out.printf("%.1fC = %.1fF%n", tp.getCelsius(), tp.getFahrenheit());

        tp.setCelsius(100);
        System.out.printf("%.1fC = %.1fF%n", tp.getCelsius(), tp.getFahrenheit());

        try {
            tp.setCelsius(-300); // rejected by the setter
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}