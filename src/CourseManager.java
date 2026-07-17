import java.util.ArrayList;

public class CourseManager {

    // List to store all courses
    private ArrayList<Course> courses;

    // Constructor
    public CourseManager() {
        courses = new ArrayList<>();
    }

    // Add a new course
    public void addCourse(String code, String title, int unit) {
        Course course = new Course(code.trim().toUpperCase(), title.trim(), unit);
        courses.add(course);
        System.out.println("Course added successfully!");
    }

    // Display all courses
    public void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n===== COURSE LIST =====");

        for (Course course : courses) {
            System.out.println(course);
            System.out.println("----------------------");
        }
    }

    // Search course by code
    public void searchCourse(String code) {

        code = code.trim().toUpperCase();

        for (Course course : courses) {

            if (course.getCourseCode().equals(code)) {

                System.out.println("\nCourse Found:");
                System.out.println(course);
                return;
            }
        }

        System.out.println("Course not found.");
    }

    // Calculate total units
    public int calculateTotalUnits() {

        int total = 0;

        for (Course course : courses) {
            total += course.getCourseUnit();
        }

        return total;
    }

    // Getter for the course list
    public ArrayList<Course> getCourses() {
        return courses;
    }

    // Setter for the course list
    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }
}
