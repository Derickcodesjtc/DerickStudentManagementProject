//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static CourseManager manager = new CourseManager();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" STUDENT COURSE MANAGEMENT SYSTEM");
        System.out.println("=================================");

        showMenu();
    }

    // Recursive Menu
    public static void showMenu() {

        System.out.println("\n========= MENU =========");
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Search Course");
        System.out.println("4. Compute Total Units");
        System.out.println("5. Save Courses");
        System.out.println("6. Load Courses");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");

        try {

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addCourse();
                    break;

                case 2:
                    manager.displayCourses();
                    break;

                case 3:
                    searchCourse();
                    break;

                case 4:
                    System.out.println("Total Units = "
                            + manager.calculateTotalUnits());
                    break;

                case 5:
                    FileManager.saveCourses(manager.getCourses());
                    break;

                case 6:
                    manager.setCourses(FileManager.loadCourses());
                    break;

                case 7:
                    System.out.println("Thank you for using the system.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }

        } catch (InputMismatchException e) {

            System.out.println("Please enter numbers only.");
            scanner.nextLine();
        }

        // Recursive call
        showMenu();
    }

    // Add Course
    public static void addCourse() {

        System.out.print("Course Code: ");
        String code = scanner.nextLine();

        System.out.print("Course Title: ");
        String title = scanner.nextLine();

        int unit = 0;

        while (true) {

            try {

                System.out.print("Course Unit: ");
                unit = scanner.nextInt();
                scanner.nextLine();
                break;

            } catch (InputMismatchException e) {

                System.out.println("Course unit must be a number.");
                scanner.nextLine();
            }
        }

        manager.addCourse(code, title, unit);
    }

    // Search Course
    public static void searchCourse() {

        System.out.print("Enter Course Code: ");
        String code = scanner.nextLine();

        manager.searchCourse(code);
    }
}