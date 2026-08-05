

/**
 * Represents a generic Animal with a name and vocalization behavior.
 * This class serves as the base class for specific animal types.
 *
 * @author Your Name
 * @version 1.0
 */
class Animal {
    /** The name of the animal. */
    protected String name;

    /**
     * Constructs a new Animal with the specified name.
     *
     * @param name the name of the animal
     */
    public Animal(String name) {
        this.name = name;
    }

    /**
     * Returns the sound this animal makes. 
     * Default implementation returns a generic quiet sound.
     *
     * @return a String representing the animal's vocalization
     */
    public String speak() {
        return " ... ";
    }

    /**
     * Generates a descriptive string combining the animal's name 
     * and the sound it makes.
     *
     * @return a descriptive phrase about the animal
     */
    public String describe() {
        return name + " says " + speak();
    }
}

/**
 * Represents a Dog, which is a specialized type of {@link Animal}.
 */
class Dog extends Animal {
    /**
     * Constructs a new Dog with the specified name.
     *
     * @param name the name of the dog
     */
    public Dog(String name) {
        super(name);
    }

    /**
     * Returns the distinct vocalization of a dog.
     *
     * @return the string "Woof"
     */
    @Override
    public String speak() {
        return "Woof";
    }
}

/**
 * Represents a Cat, which is a specialized type of {@link Animal}.
 */
class Cat extends Animal {
    /**
     * Constructs a new Cat with the specified name.
     *
     * @param name the name of the cat
     */
    public Cat(String name) {
        super(name);
    }

    /**
     * Returns the distinct vocalization of a cat.
     *
     * @return the string "Meow"
     */
    @Override
    public String speak() {
        return "Meow";
    }
}

/**
 * Demonstration class containing the main entry point to showcase
 * polymorphism using the Animal hierarchy.
 */
public class AnimalDemo {
    /**
     * Main method that creates an array of different animals and 
     * polymorphically triggers their description logic.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Animal[] animals = {
            new Dog("Rex"),
            new Cat("Cinomen")
        };

        for (Animal a : animals) {
            System.out.println(a.describe());
        }
    }
}