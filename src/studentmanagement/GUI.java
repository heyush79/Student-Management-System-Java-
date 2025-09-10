package studentmanagement;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;

public class GUI {
    private JFrame frame;
    private JTextArea outputArea;
    private Main system;

    public GUI(Main system) {
        this.system = system;
        initialize();
    }

    private void initialize() {
        // Create main frame
        frame = new JFrame("Student Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        // Create output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        // Create buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 5, 5));

        // Create buttons
        String[] buttonLabels = {
            "Add Student", "View Students", "Add Course",
            "View Courses", "Enroll Student", "Assign Grade",
            "View Grades", "Save Data", "Exit"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.addActionListener(new ButtonClickListener());
            buttonPanel.add(button);
        }

        // Add components to frame
        frame.add(buttonPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Center the frame on screen
        frame.setLocationRelativeTo(null);
    }

    public void show() {
        frame.setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            outputArea.setText(""); // Clear previous output

            try {
                switch (command) {
                    case "Add Student":
                        showAddStudentDialog();
                        break;
                    case "View Students":
                        displayStudents();
                        break;
                    case "Add Course":
                        showAddCourseDialog();
                        break;
                    case "View Courses":
                        displayCourses();
                        break;
                    case "Enroll Student":
                        showEnrollDialog();
                        break;
                    case "Assign Grade":
                        showAssignGradeDialog();
                        break;
                    case "View Grades":
                        showViewGradesDialog();
                        break;
                    case "Save Data":
                        system.saveData();
                        outputArea.setText("Data saved successfully!\n");
                        break;
                    case "Exit":
                        system.saveData();
                        JOptionPane.showMessageDialog(frame, "Goodbye!");
                        System.exit(0);
                        break;
                }
            } catch (Exception ex) {
                outputArea.setText("Error: " + ex.getMessage());
            }
        }
    }

    private void showAddStudentDialog() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField emailField = new JTextField();

        Object[] message = {
            "Student ID:", idField,
            "Name:", nameField,
            "Age:", ageField,
            "Email:", emailField
        };

        int option = JOptionPane.showConfirmDialog(frame, message, "Add Student", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String email = emailField.getText();

                // Create student and add to system
                Student student = new Student(id, name, age, email);
                // Check if student ID already exists
                if (Main.getStudents().stream().anyMatch(s -> s.getId() == id)) {
                    outputArea.setText("Student with ID " + id + " already exists.");
                } else {
                    Main.students.add(student);
                    outputArea.setText("Student added successfully!\n" + student);
                }
            } catch (NumberFormatException ex) {
                outputArea.setText("Error: Please enter valid numbers for ID and Age.");
            }
        }
    }

    private void displayStudents() {
        List<Student> students = Main.getStudents();
        StringBuilder sb = new StringBuilder("=== All Students ===\n");

        if (students.isEmpty()) {
            sb.append("No students found.\n");
        } else {
            for (Student student : students) {
                sb.append(student).append("\n");
            }
        }

        outputArea.setText(sb.toString());
    }

    private void showAddCourseDialog() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField creditsField = new JTextField();

        Object[] message = {
            "Course ID:", idField,
            "Course Name:", nameField,
            "Credits:", creditsField
        };

        int option = JOptionPane.showConfirmDialog(frame, message, "Add Course", JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION) {
            try {
                String courseId = idField.getText();
                String courseName = nameField.getText();
                int credits = Integer.parseInt(creditsField.getText());

                // Create course and add to system
                Course course = new Course(courseId, courseName, credits);
                // Check if course ID already exists
                if (Main.getCourses().stream().anyMatch(c -> c.getCourseId().equals(courseId))) {
                    outputArea.setText("Course with ID " + courseId + " already exists.");
                } else {
                    Main.courses.add(course);
                    outputArea.setText("Course added successfully!\n" + course);
                }
            } catch (NumberFormatException ex) {
                outputArea.setText("Error: Please enter valid number for Credits.");
            }
        }
    }

    private void displayCourses() {
        List<Course> courses = Main.getCourses();
        StringBuilder sb = new StringBuilder("=== All Courses ===\n");
        
        if (courses.isEmpty()) {
            sb.append("No courses found.\n");
        } else {
            for (Course course : courses) {
                sb.append(course).append("\n");
            }
        }
        
        outputArea.setText(sb.toString());
    }

    private void showEnrollDialog() {
        if (system.getStudents().isEmpty() || system.getCourses().isEmpty()) {
        JOptionPane.showMessageDialog(frame, 
            "You need to have at least one student and one course to enroll.");
        return;
        }
        String[] studentOptions = Main.students.stream()
        .map(s -> s.getId() + " - " + s.getName())
        .toArray(String[]::new);
        String studentChoice = (String) JOptionPane.showInputDialog(frame,
        "Select Student:", "Enroll Student",
        JOptionPane.QUESTION_MESSAGE, null, studentOptions, studentOptions[0]);

        if (studentChoice == null) return;
        
        int studentId = Integer.parseInt(studentChoice.split(" - ")[0]);
        Student student = system.findStudentById(studentId);
        
        // Create course selection
        String[] courseOptions = system.getCourses().stream()
            .map(c -> c.getCourseId() + " - " + c.getCourseName())
            .toArray(String[]::new);
        
        String courseChoice = (String) JOptionPane.showInputDialog(frame,
            "Select Course:", "Enroll Student",
            JOptionPane.QUESTION_MESSAGE, null, courseOptions, courseOptions[0]);
        
        if (courseChoice == null) return;
        
        String courseId = courseChoice.split(" - ")[0];
        Course course = system.findCourseById(courseId);

        // Enroll the student
        if (system.enrollStudentInCourse(studentId, courseId)) {
            outputArea.setText("Student enrolled successfully in " + course.getCourseName());
        } else {
            outputArea.setText("Failed to enroll student. They might already be enrolled.");
        }
    }

    private void showAssignGradeDialog() {
        try {
        if (Main.courses.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No courses available.");
            return;
        }

        System.out.println("DEBUG: Available courses: " + Main.courses.size());
        //step1 seelct course
        String[] courseOptions=Main.courses.stream().map(c -> c.getCourseId() + " -" + c.getCourseName()).toArray(String[]::new);
        if (courseOptions.length == 0) {
            System.out.println("DEBUG: No course options available");
            JOptionPane.showMessageDialog(frame, "No courses available.");
            return;
        }
        String courseChoice =(String) JOptionPane.showInputDialog(frame, "Select Course", "Assign Grade", JOptionPane.QUESTION_MESSAGE,null,courseOptions,courseOptions[0] );
        if(courseChoice==null || courseChoice.isEmpty()){
            System.out.println("DEBUG: User cancelled course selection");
            return;
        }
        System.out.println("DEBUG: User selected: " + courseChoice);
        String courseId=courseChoice.split(" - ")[0];
        System.out.println("DEBUG: Extracted course ID: " + courseId);
        Course course=Main.findCourseById(courseId);

        if (course == null) {
            System.out.println("DEBUG: Course not found! Available courses:");
            for (Course c : Main.courses) {
                System.out.println("  - " + c.getCourseId() + ": " + c.getCourseName());
            }
            JOptionPane.showMessageDialog(frame, 
                "Error: Course not found. Please try again.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        System.out.println("DEBUG: Course found: " + course.getCourseName());
        if (course.getEnrolledStudents() == null) {
            System.out.println("DEBUG: enrolledStudents is NULL for course: " + courseId);
            JOptionPane.showMessageDialog(frame, 
                "Error: Course enrollment data is corrupted.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //check if course has enrolled students
        if(course.getEnrolledStudents().isEmpty()){
            JOptionPane.showMessageDialog(frame, "No students enrolled in this course");
            return;
        }
        //step2 select student
        String[] studentOptions=course.getEnrolledStudents().stream().map(s -> s.getId() + " - " + s.getName()).toArray(String[]::new);
        String studentChoice=(String) JOptionPane.showInputDialog(frame, "Select Student", "Assign Grade", JOptionPane.QUESTION_MESSAGE,null,studentOptions,studentOptions[0]);
        if(studentChoice==null) return;
        int studentId=Integer.parseInt(studentChoice.split(" - ")[0]);
        Student student=Main.findStudentById(studentId);

        //step3 input grade
        String[] gradeOptions = {"A", "B", "C", "D", "F", "Incomplete"};
        String grade = (String) JOptionPane.showInputDialog(frame,
        "Select Grade for " + student.getName() + ":",
        "Assign Grade",
        JOptionPane.QUESTION_MESSAGE, null, gradeOptions, gradeOptions[0]);
    
        if (grade == null) return;
    
        // Step 5: Assign the grade
        if (system.assignGradeToStudent(studentId, courseId, grade)) {
        outputArea.setText("Grade '" + grade + "' assigned to " + 
                          student.getName() + " for " + course.getCourseName());
    } else {
        outputArea.setText("Failed to assign grade. Please try again.");
    }
    }   
    catch (Exception e) {
        outputArea.setText("Error: " + e.getMessage());
        JOptionPane.showMessageDialog(frame, "An error occurred: " + e.getMessage(), 
            "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace(); // This will help debug
    }

    }

    private void showViewGradesDialog() {
        // You'll need to implement this
        outputArea.setText("View grades functionality would go here...");
    }
}