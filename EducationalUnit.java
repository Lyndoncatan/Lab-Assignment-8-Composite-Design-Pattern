/**
 * Component Interface for the Composite Design Pattern.
 * Represents any educational unit in the New Era University hierarchy.
 * Both individual entities (leaves) and composite entities implement this interface.
 */
public interface EducationalUnit {

    /**
     * Returns the name of this educational unit.
     * @return the name of the unit
     */
    String getName();

    /**
     * Calculates and returns the total number of students
     * within this educational unit (including nested units).
     * @return the total number of students
     */
    int getNumberOfStudents();

    /**
     * Displays the details of this educational unit in a
     * clear and organized manner.
     * @param indent the indentation string for hierarchical display
     */
    void displayDetails(String indent);

    /**
     * Calculates and returns the total budget for this educational unit.
     * - For a Teacher: budget = salary
     * - For a Student: budget = -(tuition fee)
     * - For a Department: sum of teacher salaries + sum of negative tuition fees
     * - For a College: sum of budgets of all sub-units
     * @return the total budget
     */
    double getBudget();
}
