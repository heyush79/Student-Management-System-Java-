package studentmanagement;

import java.io.Serializable;
//Serializable allows us to save objects to files

public class Student implements Serializable{
    private static final long serialVersionUID= 1L;

    //fields/Attributes
    private int id;
    private String name;
    private int age;
    private String email;

    //contructoor
    public Student(int id, String name, int age,String email){
        this.id=id;
        this.name=name;
        this.age=age;
        this.email=email;
    }
    //getters and setters
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age=age;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }


    @Override //override toString method for better object represnstation
    public String toString(){
        return "Student [ID=" + id + ", Name=" + name + ", Age=" + age + ", Email=" + email + "]";
    }

    @Override //oerride equals() method to compare students based on ID
    public boolean equals(Object obj){
        if(this==obj) return true;
        if(obj ==null || getClass() !=obj.getClass()) return false;
        Student student=(Student) obj;
        return id==student.id;
    }
    @Override ///Overide hashcode when overideing equals()
    public int hashCode(){
        return Integer.hashCode(id);
    }
}

