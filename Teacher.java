/**
 * Leaf class representing a Teacher in the Composite Design Pattern.
 * A Teacher is an individual entity that cannot contain other educational units.
 */
public class Teacher implements EducationalUnit {

    private String name;
    private String subject;
    private double salary;

    /**
     * Constructs a new Teacher.
     * @param name    the name of the teacher
     * @param subject the subject the teacher teaches
     * @param salary  the salary of the teacher
     */
    public Teacher(String name, String subject, double salary) {
        this.name = name;
        this.subject = subject;
        this.salary = salary;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the subject this teacher teaches.
     * @return the subject name
     */
    public String getSubject() {
        return subject;
    }

    /**
     * Returns the salary of this teacher.
     * @return the salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * A teacher has no students.
     * @return 0
     */
    @Override
    public int getNumberOfStudents() {
        return 0;
    }

    /**
     * Displays the teacher's details.
     * @param indent the indentation for hierarchical display
     */
    @Override
    public void displayDetails(String indent) {
        System.out.println(indent + "Teacher: " + name);
        System.out.println(indent + "  Subject: " + subject);
        System.out.printf("%s  Salary: PHP %.2f%n", indent, salary);
    }

    /**
     * A teacher's budget is their salary.
     * @return the salary value
     */
    @Override
    public double getBudget() {
        return salary;
    }
}
