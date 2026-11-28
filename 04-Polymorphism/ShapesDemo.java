/**
 * The abstract base type for every shape in this example.
 *
 * <p>{@code Shape} says <em>what</em> every shape can do (report its area)
 * without saying <em>how</em>. Each subclass supplies its own formula by
 * overriding {@link #area()}. Because {@code Shape} is abstract, you can't
 * write {@code new Shape()}: you always create a specific shape.</p>
 *
 * @see Circle
 * @see Rectangle
 * @see Triangle
 */
abstract class Shape {

    /** Constructor for subclasses only. */
    protected Shape() {
    }

    /**
     * Calculates the area of this shape.
     *
     * @return the area, in square units
     */
    public abstract double area();
}

/**
 * A circle, defined by its radius.
 */
class Circle extends Shape {

    /** The distance from the center to the edge. */
    private double radius;

    /**
     * Creates a circle with the given radius.
     *
     * @param radius the radius of the circle
     */
    public Circle(double radius) {
        this.radius = radius;
    }

    /**
     * Calculates the area using the formula {@code π × radius²}.
     *
     * @return the area of the circle
     */
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

/**
 * A rectangle, defined by its width and height.
 */
class Rectangle extends Shape {

    /** The length of the horizontal side. */
    private double width;

    /** The length of the vertical side. */
    private double height;

    /**
     * Creates a rectangle with the given width and height.
     *
     * @param width  the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Calculates the area using the formula {@code width × height}.
     *
     * @return the area of the rectangle
     */
    @Override
    public double area() {
        return width * height;
    }
}

/**
 * A triangle, defined by its base and height.
 */
class Triangle extends Shape {

    /** The length of the bottom side. */
    private double base;

    /** The perpendicular distance from the base to the top corner. */
    private double height;

    /**
     * Creates a triangle with the given base and height.
     *
     * @param base   the length of the base
     * @param height the height measured at a right angle to the base
     */
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    /**
     * Calculates the area using the formula {@code ½ × base × height}.
     *
     * @return the area of the triangle
     */
    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

/**
 * Demonstrates polymorphism with {@link Shape}.
 *
 * <p>The array holds a {@link Circle}, a {@link Rectangle} and a
 * {@link Triangle}, all stored as {@code Shape}. The loop makes the same
 * call, {@code s.area()}, on each one, and Java runs the correct formula
 * for each object's actual type at runtime.</p>
 *
 * <p>Compile and run:</p>
 * <pre>
 * javac ShapesDemo.java
 * java ShapesDemo
 * </pre>
 */
public class ShapesDemo {

    /** Not meant to be instantiated: this class only holds {@link #main(String[])}. */
    private ShapesDemo() {
    }

    /**
     * Prints the area of each shape and the total area of all of them.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(3), new Rectangle(4, 5), new Triangle(6, 2) };
        double total = 0;
        // Same call, different behaviour - that's polymorphism.
        for (Shape s : shapes) {
            System.out.printf("%s: area = %.2f%n",
                    s.getClass().getSimpleName(), s.area());
            total += s.area();
        }
        System.out.printf("Total area: %.2f%n", total);
    }
}