import java.time.LocalDate;

public class Enrollment {
  public Student student;
  public Course course;
  public LocalDate enrollmentDate;
  
  public Enrollment(Student student,Course course){
    this.student=student;
    this.course=course;
    this.enrollmentDate=LocalDate.now();
    LocalDate.now();
  }
  public student getStudent(){
    return Student;
  }
  public Course getCourse(){
    return course;
  }
  public LocalDate getEnrollmentDate(){
    return enrollmentDate;
  }
  public String toString(){
    return "Enrollment[Student:"+student.getName()+",Course"+course.getCourseName()+",Date:"+enrollmentDate+"]";
  }
}
