package pre.dec07;
/*===== COURSE MANAGEMENT SYSTEM =====
1. Add Course
2. Display All Courses
3. Search Course
4. Update Course
5. Delete Course
6. Search By Genre
7. Exit
*/
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class CourseNotFoundException extends Exception {
    public CourseNotFoundException(String message) {
        super(message);
    }
}

class DuplicateCourseException extends Exception {
    public DuplicateCourseException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class Course {
    int courseId;
    String courseName;
    String coursedirector;
	String genre;
    double coursePrice;

    Course(int courseId, String courseName,
          String coursedirector, String genre,
          double coursePrice) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.coursedirector = coursedirector;
        this.genre = genre;
        this.coursePrice = coursePrice;
    }

    void display() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " +courseName);
        System.out.println("Director: " + coursedirector);
        System.out.println("Genre: " + genre);
        System.out.println("course  Price: " + coursePrice);
        System.out.println("------------------------");
    }
}

public class Coursemanagement {
	 static HashMap<Integer, Course> courses =
	            new HashMap<>();

	    static Scanner sc = new Scanner(System.in);
	    static void addCourse() throws DuplicateCourseException, InvalidPriceException  {

	        System.out.print("Enter Course ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        if (courses.containsKey(id)) {
	            throw new DuplicateCourseException(
	                    "Course ID already exists!");
	        }
	        System.out.print("Enter Course Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter CourseDirector Name: ");
	        String director = sc.nextLine();

	        System.out.print("Enter Course Price: ");
	        double price = sc.nextDouble();
	        sc.nextLine();
	        System.out.print("Enter Course Genre: ");
	        String genre = sc.nextLine();
	        	        
	        if (price <= 0) {
	            throw new InvalidPriceException(
	                    "Course price must be greater than zero!");
	        }

	        Course c = new Course(id, name, director,genre,
	                             price);

	        courses.put(id, c);

	        System.out.println("Course added successfully!");
	    }
	    // Display All Movies
	    static void displayCourse() {

	        if (courses.isEmpty()) {
	            System.out.println("No courses available!");
	            return;
	        }

	        for (Map.Entry<Integer, Course> entry :
	                courses.entrySet()) {

	            entry.getValue().display();
	        }
	    }
//search course
	    static void searchCourse() throws CourseNotFoundException {

	        System.out.print("Enter Course ID: ");
	        int id = sc.nextInt();

	        if (!courses.containsKey(id)) {
	            throw new CourseNotFoundException(
	                    "course not found!");
	        }

	        courses.get(id).display();
	    }
	    
	    // Update Course
	    static void updateCourse() throws CourseNotFoundException, InvalidPriceException {

	        System.out.print("Enter Course ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        if (!courses.containsKey(id)) {
	            throw new CourseNotFoundException(
	                    "Course not found!");
	        }

	        Course c = courses.get(id);
	        System.out.print("Enter New course Name: ");
	        c.courseName = sc.nextLine();

	        System.out.print("Enter New courseDirector: ");
	        c.coursedirector = sc.nextLine();

	        System.out.print("Enter New Genre: ");
	        c.genre = sc.nextLine();

	        System.out.print("Enter New course Price: ");
	        double price = sc.nextDouble();

	        if (price <= 0) {
	            throw new InvalidPriceException(
	                    "Invalid course price!");
	        }

	        c. coursePrice = price;

	        System.out.println("Course updated successfully!");
	    }
	    // Delete Movie
	    static void deleteCourse() throws CourseNotFoundException {

	        System.out.print("Enter Course ID: ");
	        int id = sc.nextInt();

	        if (!courses.containsKey(id)) {
	            throw new CourseNotFoundException(
	                    "Course not found!");
	        }

	        courses.remove(id);

	        System.out.println("Course deleted successfully!");
	    }

	 // Search by Genre
	    static void searchByGenre() {

	        sc.nextLine();

	        System.out.print("Enter Genre: ");
	        String genre = sc.nextLine();

	        boolean found = false;

	        for (Course c : courses.values()) {

	            if (c.genre.equalsIgnoreCase(genre)) {
	                c.display();
	                found = true;
	            }
	        }

	        if (!found) {
	            System.out.println("No course found in this genre!");
	        }
	    }

	public static void main(String[] args) {
	

        int choice = 0;

        do {
            try {
                System.out.println("\n===== Course MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Course");
                System.out.println("2. Display All Course");
                System.out.println("3. Search Course");
                System.out.println("4. Update Course");
                System.out.println("5. Delete Course");
                System.out.println("6. Search By Genre");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addCourse();
                        break;

                    case 2:
                        displayCourse();
                        break;

                    case 3:
                        searchCourse();
                        break;

                    case 4:
                        updateCourse();
                        break;

                    case 5:
                        deleteCourse();
                        break;

                    case 6:
                        searchByGenre();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (CourseNotFoundException |
                     DuplicateCourseException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}

	
