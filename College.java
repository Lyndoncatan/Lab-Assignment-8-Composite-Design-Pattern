import java.util.ArrayList;
import java.util.List;

/**
 * Composite class representing a College in the Composite Design Pattern.
 * A College can contain Departments, Teachers, Students, and even other Colleges.
 */
public class College implements EducationalUnit {

    private String name;
    private List<EducationalUnit> units;

    /**
     * Constructs a new College.
     * @param name the name of the college
     */
    public College(String name) {
        this.name = name;
        this.units = new ArrayList<>();
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Adds an educational unit (College, Department, Teacher, or Student) to this college.
     * @param unit the educational unit to add
     */
    public void add(EducationalUnit unit) {
        units.add(unit);
    }

    /**
     * Removes an educational unit from this college.
     * @param unit the educational unit to remove
     */
    public void remove(EducationalUnit unit) {
        units.remove(unit);
    }

    /**
     * Returns the list of child educational units.
     * @return the list of units in this college
     */
    public List<EducationalUnit> getChildren() {
        return units;
    }

    /**
     * Calculates the total number of students in this college,
     * including students in departments and sub-colleges.
     * @return total number of students
     */
    @Override
    public int getNumberOfStudents() {
        int total = 0;
        for (EducationalUnit unit : units) {
            total += unit.getNumberOfStudents();
        }
        return total;
    }

    /**
     * Displays the college's details and recursively displays
     * all child units with increased indentation.
     * @param indent the indentation for hierarchical display
     */
    @Override
    public void displayDetails(String indent) {
        System.out.println(indent + "College: " + name);
        System.out.println(indent + "  Number of Students: " + getNumberOfStudents());
        System.out.printf("%s  Budget: PHP %.2f%n", indent, getBudget());
        System.out.println(indent + "  Units:");
        for (EducationalUnit unit : units) {
            unit.displayDetails(indent + "    ");
        }
    }

    /**
     * Calculates the total budget for this college.
     * Budget = sum of budgets of all sub-units (departments, teachers, students, sub-colleges).
     * @return the total budget
     */
    @Override
    public double getBudget() {
        double total = 0;
        for (EducationalUnit unit : units) {
            total += unit.getBudget();
        }
        return total;
    }
}
