import java.util.ArrayList;
import java.util.List;

/**
 * Composite class representing a Department in the Composite Design Pattern.
 * A Department can contain Teachers and Students.
 */
public class Department implements EducationalUnit {

    private String name;
    private List<EducationalUnit> units;

    /**
     * Constructs a new Department.
     * @param name the name of the department
     */
    public Department(String name) {
        this.name = name;
        this.units = new ArrayList<>();
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Adds an educational unit (Teacher or Student) to this department.
     * @param unit the educational unit to add
     */
    public void add(EducationalUnit unit) {
        units.add(unit);
    }

    /**
     * Removes an educational unit from this department.
     * @param unit the educational unit to remove
     */
    public void remove(EducationalUnit unit) {
        units.remove(unit);
    }

    /**
     * Returns the list of child educational units.
     * @return the list of units in this department
     */
    public List<EducationalUnit> getChildren() {
        return units;
    }

    /**
     * Calculates the total number of students in this department
     * by summing the student counts of all child units.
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
     * Displays the department's details and recursively displays
     * all child units with increased indentation.
     * @param indent the indentation for hierarchical display
     */
    @Override
    public void displayDetails(String indent) {
        System.out.println(indent + "Department: " + name);
        System.out.println(indent + "  Number of Students: " + getNumberOfStudents());
        System.out.printf("%s  Budget: PHP %.2f%n", indent, getBudget());
        System.out.println(indent + "  Members:");
        for (EducationalUnit unit : units) {
            unit.displayDetails(indent + "    ");
        }
    }

    /**
     * Calculates the total budget for this department.
     * Budget = sum of teacher salaries + sum of (negative) student tuition fees.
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
