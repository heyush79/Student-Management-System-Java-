package studentmanagement;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    // Method to save objects to a file
    public static void saveToFile(String filename, Object data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(// Create ObjectOutputStream to write objects to file
                new FileOutputStream(filename))) {
            oos.writeObject(data);// Serialize the object
            System.out.println("Data successfully saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving data to file: " + e.getMessage());
        }
    }
    
    // Method to load objects from a file
    public static Object loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(// Create ObjectInputStream to read objects from file
                new FileInputStream(filename))) {
            return ois.readObject(); // Deserialize the object
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data from file: " + e.getMessage());
            return null;
        }
    }
    
    // Method to save students to a text file (alternative implementation)
    public static void saveStudentsToTextFile(String filename, List<Student> students) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {// Create PrintWriter to write text to file
            for (Student student : students) {
                writer.println(student.getId() + "," + // Write student details in CSV format
                              student.getName() + "," + 
                              student.getAge() + "," + 
                              student.getEmail());
            }
            System.out.println("Students saved to text file: " + filename);
        } catch (IOException e) {
            System.err.println("Error saving students to text file: " + e.getMessage());
        }
    }
    
    // Method to load students from a text file
    public static List<Student> loadStudentsFromTextFile(String filename) {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {// Create BufferedReader to read text from file
            String line;
            while ((line = reader.readLine()) != null) {// Read each line
                String[] parts = line.split(",");// Split line by commas
                if (parts.length == 4) {// Expecting 4 parts: id, name, age, email
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    String email = parts[3].trim();
                    students.add(new Student(id, name, age, email));
                }
            }
            System.out.println("Students loaded from text file: " + filename);
        } catch (IOException e) {
            System.err.println("Error loading students from text file: " + e.getMessage());
        }
        return students;
    }
}