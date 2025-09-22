import java.util.*;

public class Student {
  public String studentId;
  public String name;
  
  public Student(String studentId,String name){
    this.studentId=studentId;
    this.name=name;
  }
  public String getStudentId(){
    return studentId;
  }
  public String getName(){
    return name;
  }
  public String toString(){
    return "ID:"+studentId+",Name:"+name;
  }
}
