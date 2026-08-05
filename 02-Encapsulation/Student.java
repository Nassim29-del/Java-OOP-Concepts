/**
 * Represents a student with a name and grade.
 * <p>
 * The student's grade is encapsulated and cannot be modified directly.
 * Grades can only be changed using the {@code addPoints()} and
 * {@code deductPoints()} methods, which enforce valid grade limits.
 */
class Student {

    /** The student's name. */
    private String name;

    /** The student's current grade (0–100). */
    private double grade;

    /**
     * Constructs a Student with the specified name and initial grade.
     *
     * @param name the student's name
     * @param grade the student's initial grade
     */
    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    /**
     * Returns the student's name.
     *
     * @return the student's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the student's current grade.
     * <p>
     * This is a read-only property because there is no setter method.
     *
     * @return the student's current grade
     */
    public double getGrade() {
        return grade;
    }

    /**
     * Adds points to the student's grade.
     *
     * @param points the number of points to add
     * @throws IllegalArgumentException if {@code points} is less than or equal to
     *                                  zero, or if adding the points would make
     *                                  the grade exceed 100
     */
    public void addPoints(double points) {
        if (points <= 0) {
            throw new IllegalArgumentException("Points added must be positive.");
        }
        if (grade + points > 100) {
            throw new IllegalArgumentException("Grade cannot exceed 100.");
        }
        grade += points;
    }

    /**
     * Deducts points from the student's grade.
     *
     * @param points the number of points to deduct
     * @throws IllegalArgumentException if deducting the points would make the
     *                                  grade less than 0
     */
    public void deductPoints(double points) {
        if (points > grade) {
            throw new IllegalArgumentException("Grade cannot go below 0.");
        }
        grade -= points;
    }
}

/**
 * Demonstrates the Student class and its encapsulation.
 * <p>
 * Creates a student, updates the grade using the provided methods,
 * displays the result, and demonstrates exception handling when
 * an invalid operation is attempted.
 */
class StudentGradeDemo {

    /**
     * The main entry point of the program.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Student student = new Student("Alice", 80);

        student.addPoints(10);
        student.deductPoints(5);

        System.out.printf("%s's grade: %.1f%n",
                student.getName(), student.getGrade());

        try {
            student.deductPoints(1000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}