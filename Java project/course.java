import java.util.*;

public class Course {
    public String courseCode;
    public String courseName;
    private int capacity;
    
    public Course(String courseCode,String courseName,int capacity){
      this.courseCode=courseCode;
      this.courseName=courseName;
      this.capacity=capacity;
    }
    private String getCourseCode(){
      return courseCode;
    }
    public String getCourseName(){
      return courseName;
    }
    public int getCapacity(){
      return capacity;
    }
    public String toString(){
      return "Code:"+courseCode+",Name:"+courseName+",Max Capacity:"+capacity;
    }
}