public class Course {

    // Instance variables
    private String courseCode;
    private String courseTitle;
    private int courseUnit;

    // Constructor
    public Course(String courseCode, String courseTitle, int courseUnit) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.courseUnit = courseUnit;
    }

    // Getter for course code
    public String getCourseCode() {
        return courseCode;
    }

    // Setter for course code
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    // Getter for course title
    public String getCourseTitle() {
        return courseTitle;
    }

    // Setter for course title
    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    // Getter for course unit
    public int getCourseUnit() {
        return courseUnit;
    }

    // Setter for course unit
    public void setCourseUnit(int courseUnit) {
        this.courseUnit = courseUnit;
    }

    // Display course information
    @Override
    public String toString() {
        return "Course Code: " + courseCode +
                "\nCourse Title: " + courseTitle +
                "\nCourse Unit: " + courseUnit;
    }
}
