import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "courses.txt";

    // Save courses to file
    public static void saveCourses(ArrayList<Course> courses) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Course course : courses) {

                writer.println(course.getCourseCode() + "," +
                        course.getCourseTitle() + "," +
                        course.getCourseUnit());
            }

            System.out.println("Courses saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving courses: " + e.getMessage());
        }
    }

    // Load courses from file
    public static ArrayList<Course> loadCourses() {

        ArrayList<Course> courses = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            System.out.println("No saved course file found.");
            return courses;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    String code = data[0];
                    String title = data[1];
                    int unit = Integer.parseInt(data[2]);

                    courses.add(new Course(code, title, unit));
                }
            }

            System.out.println("Courses loaded successfully!");

        } catch (IOException e) {

            System.out.println("Error loading courses: " + e.getMessage());

        } catch (NumberFormatException e) {

            System.out.println("Invalid data found in file.");
        }

        return courses;
    }
}
