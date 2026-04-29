/**
 * Client program that demonstrates the Composite Design Pattern
 * for the New Era University organizational structure.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=============================================================");
        System.out.println("  NEW ERA UNIVERSITY - Composite Design Pattern Demo");
        System.out.println("=============================================================\n");

        // -------------------------------------------------------
        // 1. Create Teachers
        // -------------------------------------------------------
        Teacher teacher1 = new Teacher("Prof. Juan Dela Cruz", "Data Structures", 45000.00);
        Teacher teacher2 = new Teacher("Prof. Maria Santos", "Operating Systems", 48000.00);
        Teacher teacher3 = new Teacher("Prof. Jose Rizal", "Web Development", 42000.00);
        Teacher teacher4 = new Teacher("Prof. Andres Bonifacio", "Database Management", 47000.00);
        Teacher teacher5 = new Teacher("Prof. Emilio Aguinaldo", "Financial Accounting", 50000.00);
        Teacher teacher6 = new Teacher("Prof. Apolinario Mabini", "Marketing Management", 46000.00);
        Teacher teacher7 = new Teacher("Prof. Gabriela Silang", "Network Security", 52000.00);

        // -------------------------------------------------------
        // 2. Create Students
        // -------------------------------------------------------
        Student student1 = new Student("Alice Reyes", "NEU-2026-001", 55000.00);
        Student student2 = new Student("Bob Garcia", "NEU-2026-002", 55000.00);
        Student student3 = new Student("Charlie Lim", "NEU-2026-003", 55000.00);
        Student student4 = new Student("Diana Cruz", "NEU-2026-004", 55000.00);
        Student student5 = new Student("Edward Tan", "NEU-2026-005", 55000.00);
        Student student6 = new Student("Faye Mendoza", "NEU-2026-006", 58000.00);
        Student student7 = new Student("George Villanueva", "NEU-2026-007", 58000.00);
        Student student8 = new Student("Hannah Bautista", "NEU-2026-008", 58000.00);
        Student student9 = new Student("Ivan Ramos", "NEU-2026-009", 60000.00);
        Student student10 = new Student("Julia Aquino", "NEU-2026-010", 60000.00);

        // -------------------------------------------------------
        // 3. Create Departments and add Teachers & Students
        // -------------------------------------------------------

        // Department of Computer Science
        Department csDept = new Department("Department of Computer Science");
        csDept.add(teacher1);
        csDept.add(teacher2);
        csDept.add(student1);
        csDept.add(student2);
        csDept.add(student3);

        // Department of Information Technology
        Department itDept = new Department("Department of Information Technology");
        itDept.add(teacher3);
        itDept.add(teacher4);
        itDept.add(student4);
        itDept.add(student5);

        // Department of Accountancy
        Department acctDept = new Department("Department of Accountancy");
        acctDept.add(teacher5);
        acctDept.add(student6);
        acctDept.add(student7);

        // Department of Marketing
        Department mktDept = new Department("Department of Marketing");
        mktDept.add(teacher6);
        mktDept.add(student8);

        // Department of Cybersecurity
        Department cyberDept = new Department("Department of Cybersecurity");
        cyberDept.add(teacher7);
        cyberDept.add(student9);
        cyberDept.add(student10);

        // -------------------------------------------------------
        // 4. Create Colleges and add Departments
        // -------------------------------------------------------

        // College of Engineering
        College collegeOfEngineering = new College("College of Engineering");
        collegeOfEngineering.add(csDept);
        collegeOfEngineering.add(itDept);

        // College of Business
        College collegeOfBusiness = new College("College of Business");
        collegeOfBusiness.add(acctDept);
        collegeOfBusiness.add(mktDept);

        // College of Computing (sub-college example)
        College collegeOfComputing = new College("College of Computing");
        collegeOfComputing.add(cyberDept);

        // Add College of Computing as a sub-college of College of Engineering
        collegeOfEngineering.add(collegeOfComputing);

        // -------------------------------------------------------
        // 5. Create the University (top-level College composite)
        // -------------------------------------------------------
        College university = new College("New Era University");
        university.add(collegeOfEngineering);
        university.add(collegeOfBusiness);

        // -------------------------------------------------------
        // 6. Display full hierarchy details
        // -------------------------------------------------------
        System.out.println("-------------------------------------------------------------");
        System.out.println("  FULL UNIVERSITY HIERARCHY");
        System.out.println("-------------------------------------------------------------");
        university.displayDetails("");

        // -------------------------------------------------------
        // 7. Display total number of students
        // -------------------------------------------------------
        System.out.println("\n-------------------------------------------------------------");
        System.out.println("  STUDENT COUNT SUMMARY");
        System.out.println("-------------------------------------------------------------");
        System.out.println("Total students in " + university.getName() + ": " + university.getNumberOfStudents());
        System.out.println("Total students in " + collegeOfEngineering.getName() + ": " + collegeOfEngineering.getNumberOfStudents());
        System.out.println("Total students in " + collegeOfBusiness.getName() + ": " + collegeOfBusiness.getNumberOfStudents());
        System.out.println("Total students in " + collegeOfComputing.getName() + ": " + collegeOfComputing.getNumberOfStudents());
        System.out.println("Total students in " + csDept.getName() + ": " + csDept.getNumberOfStudents());
        System.out.println("Total students in " + itDept.getName() + ": " + itDept.getNumberOfStudents());

        // -------------------------------------------------------
        // 8. Display total budget
        // -------------------------------------------------------
        System.out.println("\n-------------------------------------------------------------");
        System.out.println("  BUDGET SUMMARY");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("Total budget for %s: PHP %.2f%n", university.getName(), university.getBudget());
        System.out.printf("Total budget for %s: PHP %.2f%n", collegeOfEngineering.getName(), collegeOfEngineering.getBudget());
        System.out.printf("Total budget for %s: PHP %.2f%n", collegeOfBusiness.getName(), collegeOfBusiness.getBudget());
        System.out.printf("Total budget for %s: PHP %.2f%n", csDept.getName(), csDept.getBudget());
        System.out.printf("Total budget for %s: PHP %.2f%n", itDept.getName(), itDept.getBudget());

        System.out.println("\n=============================================================");
        System.out.println("  END OF DEMO");
        System.out.println("=============================================================");
    }
}
