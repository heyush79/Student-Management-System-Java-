package studentmanagement;

import java.util.*;
import java.util.stream.Collectors;
import javax.swing.SwingUtilities;

public class Main {
    public static List<Student> students = new ArrayList<>();
    public static List<Course> courses = new ArrayList<>();
    public static List<Enrollment> enrollments = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);//
    
    public static void main(String[] args) {
        loadData(); // Try to load existing data
        // Ask user if they want CLI or GUI
        System.out.println("Choose interface:");
        System.out.println("1. Command Line Interface (CLI)");
        System.out.println("2. Graphical User Interface (GUI)");
        System.out.print("Enter choice (1 or 2): ");
        
        int choice = getIntInput("");
        if (choice == 2) {
            // Start GUI
            SwingUtilities.invokeLater(() -> {
                GUI gui = new GUI(new Main());
                gui.show();
            });
        } else {
            // Start CLI
            startCLI();
        }
    }
    private static void startCLI() {
        boolean running = true;
        while (running) {
            displayMenu();//
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    addCourse();
                    break;
                case 4:
                    viewCourses();
                    break;
                case 5:
                    enrollStudentInCourse();
                    break;
                case 6:
                    assignGrade();
                    break;
                case 7:
                    viewStudentGrades();
                    break;
                case 8:
                    saveData();
                    break;
                case 9:
                    running = false;
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Add Course");
        System.out.println("4. View Courses");
        System.out.println("5. Enroll Student in Course");
        System.out.println("6. Assign Grade to Student");
        System.out.println("7. View Student Grades");
        System.out.println("8. Save Data");
        System.out.println("9. Exit");
        System.out.println("=================================");
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next(); // Clear invalid input
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Clear the newline character
        return input;
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        int id = getIntInput("Enter Student ID: ");
        
        // Check if student ID already exists
        if (students.stream().anyMatch(s -> s.getId() == id)) {
            System.out.println("Student with ID " + id + " already exists.");
            return;
        }
        
        String name = getStringInput("Enter Student Name: ");
        int age = getIntInput("Enter Student Age: ");
        String email = getStringInput("Enter Student Email: ");
        
        Student student = new Student(id, name, age, email);
        students.add(student);
        System.out.println("Student added successfully!");
    }
    
    private static void viewStudents() {
        System.out.println("\n--- All Students ---");
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(System.out::println);
        }
    }
    
    static void addCourse() {
        System.out.println("\n--- Add New Course ---");
        String courseId = getStringInput("Enter Course ID: ");
        
        // Check if course ID already exists
        if (courses.stream().anyMatch(c -> c.getCourseId().equals(courseId))) {
            System.out.println("Course with ID " + courseId + " already exists.");
            return;
        }
        
        String courseName = getStringInput("Enter Course Name: ");
        int credits = getIntInput("Enter Course Credits: ");
        
        Course course = new Course(courseId, courseName, credits);
        courses.add(course);
        System.out.println("Course added successfully!");
    }
    
    private static void viewCourses() {
        System.out.println("\n--- All Courses ---");
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            courses.forEach(System.out::println);
        }
    }
    
    static void enrollStudentInCourse() {
        System.out.println("\n--- Enroll Student in Course ---");
        
        if (students.isEmpty() || courses.isEmpty()) {
            System.out.println("You need to have at least one student and one course to enroll.");
            return;
        }
        
        viewStudents();
        int studentId = getIntInput("Enter Student ID to enroll: ");
        
        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }
        
        viewCourses();
        String courseId = getStringInput("Enter Course ID to enroll in: ");
        
        Course course = findCourseById(courseId);
        if (course == null) {
            System.out.println("Course with ID " + courseId + " not found.");
            return;
        }
        
        // Check if student is already enrolled
        if (course.getEnrolledStudents().contains(student)) {
            System.out.println("Student is already enrolled in this course.");
            return;
        }
        
        // Enroll the student
        if (course.enrollStudent(student)) {
            // Create or update enrollment
            Enrollment enrollment = findEnrollmentByCourse(course);
            if (enrollment == null) {
                enrollment = new Enrollment(course);
                enrollments.add(enrollment);
            }
            System.out.println("Student enrolled successfully in " + course.getCourseName());
        } else {
            System.out.println("Failed to enroll student.");
        }
    }
    // Add this for GUI
    public boolean enrollStudentInCourse(int studentId, String courseId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }
        
        Course course = findCourseById(courseId);
        if (course == null) {
            return false;
        }
        
        // Check if student is already enrolled
        if (course.getEnrolledStudents().contains(student)) {
            return false;
        }
        
        // Enroll the student
        if (course.enrollStudent(student)) {
            // Create or update enrollment
            Enrollment enrollment = findEnrollmentByCourse(course);
            if (enrollment == null) {
                enrollment = new Enrollment(course);
                enrollments.add(enrollment);
            }
            return true;
        }
        
        return false;
    }
    
    private static void assignGrade() {
        System.out.println("\n--- Assign Grade to Student ---");
        
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found. Please enroll students in courses first.");
            return;
        }
        
        viewCourses();
        String courseId = getStringInput("Enter Course ID: ");
        
        Course course = findCourseById(courseId);
        if (course == null) {
            System.out.println("Course with ID " + courseId + " not found.");
            return;
        }
        
        Enrollment enrollment = findEnrollmentByCourse(course);
        if (enrollment == null || course.getEnrolledStudents().isEmpty()) {
            System.out.println("No students enrolled in this course.");
            return;
        }
        
        System.out.println("\nStudents enrolled in " + course.getCourseName() + ":");
        course.getEnrolledStudents().forEach(System.out::println);
        
        int studentId = getIntInput("Enter Student ID to assign grade: ");
        
        // Check if student is enrolled
        boolean isEnrolled = course.getEnrolledStudents().stream()
                .anyMatch(s -> s.getId() == studentId);
        
        if (!isEnrolled) {
            System.out.println("Student with ID " + studentId + " is not enrolled in this course.");
            return;
        }
        
        String grade = getStringInput("Enter Grade (e.g., A, B, C, D, F): ");
        
        if (enrollment.assignGrade(studentId, grade)) {
            System.out.println("Grade assigned successfully!");
        } else {
            System.out.println("Failed to assign grade.");
        }
    }
    public static boolean assignGradeToStudent(int studentId, String courseId, String grade) {
    // Input validation
    if (courseId == null || courseId.trim().isEmpty()) {
        System.out.println("Error: Course ID cannot be null or empty.");
        return false;
    }
    
    if (grade == null || grade.trim().isEmpty()) {
        System.out.println("Error: Grade cannot be null or empty.");
        return false;
    }
    
    // Check if course exists
    System.out.println("Looking for course with ID: " + courseId);
    Course course = findCourseById(courseId);
    if (course == null) {
        System.out.println("ERROR: Course with ID '" + courseId + "' not found.");
        System.out.println("Available courses: " + courses.stream()
            .map(Course::getCourseId)
            .collect(Collectors.toList()));
        return false;
    }
    
    System.out.println("Looking for student with ID: " + studentId);
    Student student = findStudentById(studentId);
    if (student == null) {
        System.out.println("ERROR: Student with ID " + studentId + " not found.");
        System.out.println("Available students: " + students.stream()
            .map(s -> String.valueOf(s.getId()))
            .collect(Collectors.toList()));
        return false;
    }
    
    // Check if student is enrolled in the course
    if (course.getEnrolledStudents() == null) {
        System.out.println("ERROR: enrolledStudents list is null for course " + courseId);
        return false;
    }
    
    boolean isEnrolled = course.getEnrolledStudents().stream()
            .anyMatch(s -> s.getId() == studentId);
    
    if (!isEnrolled) {
        System.out.println("Student with ID " + studentId + " is not enrolled in course " + courseId);
        System.out.println("Enrolled students: " + course.getEnrolledStudents().stream()
            .map(s -> String.valueOf(s.getId()))
            .collect(Collectors.toList()));
        return false;
    }
    
    // Find or create enrollment record
    Enrollment enrollment = findEnrollmentByCourse(course);
    if (enrollment == null) {
        enrollment = new Enrollment(course);
        enrollments.add(enrollment);
        System.out.println("Created new enrollment record for course: " + course.getCourseName());
    }
    
    // Assign the grade
    if (enrollment.assignGrade(studentId, grade)) {
        System.out.println("Grade '" + grade + "' assigned successfully to student ID " + 
                          studentId + " for course " + course.getCourseName());
        return true;
    } else {
        System.out.println("Failed to assign grade.");
        return false;
    }
}
    
    private static void viewStudentGrades() {
        System.out.println("\n--- View Student Grades ---");
        
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        viewStudents();
        int studentId = getIntInput("Enter Student ID to view grades: ");
        
        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }
        
        System.out.println("\nGrades for " + student.getName() + ":");
        boolean hasGrades = false;
        
        for (Enrollment enrollment : enrollments) {
            String grade = enrollment.getGrade(studentId);
            if (!grade.equals("No grade assigned")) {
                System.out.println(enrollment.getCourse().getCourseName() + ": " + grade);
                hasGrades = true;
            }
        }
        
        if (!hasGrades) {
            System.out.println("No grades assigned for this student.");
        }
    }
    
    static void saveData() {
        // Save students list
        FileManager.saveToFile("students.dat", students);
        
        // Save courses list
        FileManager.saveToFile("courses.dat", courses);
        
        // Save enrollments list
        FileManager.saveToFile("enrollments.dat", enrollments);
        
        // Also save to text file for readability
        FileManager.saveStudentsToTextFile("students.txt", students);
        
        System.out.println("All data saved successfully!");
    }
    
    private static void loadData() {
        // Try to load students
        Object loadedStudents = FileManager.loadFromFile("students.dat");
        if (loadedStudents != null) {
            students = (List<Student>) loadedStudents;
        }
        
        // Try to load courses
        Object loadedCourses = FileManager.loadFromFile("courses.dat");
        if (loadedCourses != null) {
            courses = (List<Course>) loadedCourses;
        }
        
        // Try to load enrollments
        Object loadedEnrollments = FileManager.loadFromFile("enrollments.dat");
        if (loadedEnrollments != null) {
            enrollments = (List<Enrollment>) loadedEnrollments;
        }
        
        System.out.println("Data loaded successfully (if available).");
    }
    
    // Helper methods
    static Student findStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    // public static Course findCourseById(String id) {
    //     System.out.println("Searching for course ID: " + id);
    //     System.out.println("Available courses: " + courses.stream()
    //     .map(Course::getCourseId)
    //     .collect(Collectors.toList()));
    //     return courses.stream()
    //             .filter(c -> c.getCourseId().equals(id))
    //             .findFirst()
    //             .orElse(null);
    // }
    public static Course findCourseById(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("DEBUG: findCourseById called with null or empty ID");
            return null;
        }
        
        System.out.println("DEBUG: Searching for course ID: '" + id + "'");
        
        for (Course course : courses) {
            System.out.println("DEBUG: Checking course: '" + course.getCourseId() + "'");
            if (course.getCourseId().equals(id)) {
                System.out.println("DEBUG: Course found: " + course.getCourseName());
                return course;
            }
        }
        
        System.out.println("DEBUG: Course not found with ID: '" + id + "'");
        System.out.println("DEBUG: Available courses:");
        for (Course course : courses) {
            System.out.println("  - " + course.getCourseId() + ": " + course.getCourseName());
        }
        
        return null;
   }
    
    private static Enrollment findEnrollmentByCourse(Course course) {
        return enrollments.stream()
                .filter(e -> e.getCourse().equals(course))
                .findFirst()
                .orElse(null);
    }
    public static List<Student> getStudents() {
        return students;
    }
    public static List<Course> getCourses() {
        return courses;
    }
}
