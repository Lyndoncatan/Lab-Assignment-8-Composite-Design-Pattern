/**
 * Leaf class representing a Student in the Composite Design Pattern.
 * A Student is an individual entity that cannot contain other educational units.
 */
public class Student implements EducationalUnit {

    private String name;
    private String studentId;
    private double tuitionFee;

    /**
     * Constructs a new Student.
     * @param name       the name of the student
     * @param studentId  the unique student ID
     * @param tuitionFee the tuition fee the student pays
     */
    public Student(String name, String studentId, double tuitionFee) {
        this.name = name;
        this.studentId = studentId;
        this.tuitionFee = tuitionFee;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the unique student ID.
     * @return the student ID
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Returns the tuition fee.
     * @return the tuition fee
     */
    public double getTuitionFee() {
        return tuitionFee;
    }

    /**
     * A single student counts as 1.
     * @return 1
     */
    @Override
    public int getNumberOfStudents() {
        return 1;
    }

    /**
     * Displays the student's details.
     * @param indent the indentation for hierarchical display
     */
    @Override
    public void displayDetails(String indent) {
        System.out.println(indent + "Student: " + name);
        System.out.println(indent + "  Student ID: " + studentId);
        System.out.printf("%s  Tuition Fee: PHP %.2f%n", indent, tuitionFee);
    }

    /**
     * A student's budget is the negative value of their tuition fee.
     * @return the negative tuition fee
     */
    @Override
    public double getBudget() {
        return -tuitionFee;
    }
}
