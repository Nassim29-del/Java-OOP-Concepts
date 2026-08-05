/**
 * Represents a standard employee with a name and a monthly salary.
 * This class serves as a base class for specialized employee types.
 * * @author Nasim Bidel
 * @version 1.0
 */
class Employee {
    /** The name of the employee. */
    protected String name;
    
    /** The monthly salary of the employee. */
    protected double salary;

    /**
     * Constructs a new Employee with the specified name and monthly salary.
     *
     * @param name   the name of the employee
     * @param salary the monthly salary of the employee
     */
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    /**
     * Calculates and returns the total annual pay for the employee
     * based on their monthly salary over 12 months.
     *
     * @return the total annual pay
     */
    public double annualPay() {
        return salary * 12;
    }

    /**
     * Retrieves the name of the employee.
     *
     * @return the employee's name
     */
    public String getName() {
        return name;
    }
}

/**
 * Represents a Manager, which is a specialized type of {@link Employee}.
 * A manager possesses all employee traits but includes an additional 
 * annual bonus and unique pay calculation logic.
 */
class Manager extends Employee {
    /** The annual bonus amount for the manager. */
    private double bonus;

    /**
     * Constructs a new Manager by reusing the parent Employee constructor
     * and initializing the manager's specific bonus.
     *
     * @param name   the name of the manager
     * @param salary the monthly base salary of the manager
     * @param bonus  the annual bonus amount for the manager
     */
    public Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    /**
     * Calculates the total annual pay for the manager.
     * This extends the base employee annual pay logic by adding the annual bonus.
     *
     * @return the total annual pay including base salary and bonus
     */
    @Override
    public double annualPay() {
        return super.annualPay() + bonus;
    }
}

/**
 * Demonstration class containing the main entry point to showcase 
 * the functionality of the Employee and Manager classes.
 */
public class EmployeeDemo {
    /**
     * Main method that creates instances of Employee and Manager, 
     * and prints their annual pay details to the console.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Employee e1 = new Employee("Alice", 4000);
        Manager m1 = new Manager("Bob", 6500, 10000);

        System.out.println("---------Employee Diagram ---------");
        System.out.printf("%s : $%.0f%n", e1.getName(), e1.annualPay());
        System.out.printf("%s : $%.0f%n", m1.getName(), m1.annualPay());
    }
}