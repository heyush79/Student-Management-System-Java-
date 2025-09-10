package studentmanagement;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable{
    private static final long serialVersionUID=1L;
    //fileds
    private String courseId;
    private String courseName;
    private int credits;
    private List<Student> enrolledStudents;

    //contructor
    public Course(String courseId, String courseName, int credits){
        this.courseId=courseId;
        this.courseName=courseName;
        this.credits=credits;
        this.enrolledStudents = new ArrayList<>();
        System.out.println("DEBUG: Created new course: " + courseId);
    }
    //getters and setters
    public String getCourseId(){
        return courseId;
    }
    public void setCourseId(String courseId){
        this.courseId=courseId;
    }
    public String getCourseName(){
        return courseName;
    }
    public void setCourseName(String courseName){
        this.courseName=courseName;
    }
    public int getCredits(){
        return credits;
    }
    public void setCredits(int credits){
        this.credits=credits;
    }
    public List<Student> getEnrolledStudents(){
        if (enrolledStudents == null) {
        System.out.println("WARNING: enrolledStudents was null, initialized new list");
        enrolledStudents = new ArrayList<>();
        }
        return enrolledStudents;
    }
    //method to enroll a student in this corse
    public boolean enrollStudent(Student student){
        if(!enrolledStudents.contains(student)){
            enrolledStudents.add(student);
            return true;
        }
        return false;
    }
    //method to remove a student from this course
    public boolean removeStudent(Student student){
        return enrolledStudents.remove(student);
    }
    
    @Override
    public boolean equals(Object obj){
        if(this==obj) return true;
        if(obj==null || getClass()!= obj.getClass()) return false;
        Course course =(Course) obj;
        return courseId.equals(course.courseId);
    }

    @Override
    public int hashCode(){
        return courseId.hashCode();
    }

    @Override
    public String toString(){
        return "Course [ID=" + courseId + ", Name=" + courseName + ", Credits=" + credits + "]";
    }
}
