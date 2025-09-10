package studentmanagement;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;


public class Enrollment implements Serializable {
    private static final long serialVersionUID= 1L;
    
    //map to store student grades :key =studentId, value=grade
    private Map<Integer, String> grades;
    private Course course;
    //contructor
    public Enrollment(Course course){
        this.course=course;
        this.grades = new HashMap<>();
    }
    //method to assign grade to a student
    public boolean assignGrade(int studentId, String grade){
        if(course.getEnrolledStudents().stream().anyMatch(s -> s.getId() == studentId)){
            grades.put(studentId, grade);
            return true;
        }
        return false;
    }
    //method to get student grade
    public String getGrade(int studentId){
        return grades.getOrDefault(studentId, "No grade assigned");
    }
    public Map<Integer, String>getGrades(){
        return grades;
    }
    public Course getCourse() {
        return course;
    }
    @Override
    public String toString(){
        return "Enrollment [Course=" + course.getCourseName() + ", Grades=" + grades + "]";
    }
    
}
