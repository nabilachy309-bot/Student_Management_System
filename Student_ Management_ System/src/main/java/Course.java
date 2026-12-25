import java.io.Serializable;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int courseId; private String courseName, department; 
    private double credit;
    public Course(int id,String name,double credit,String department){
        this.courseId=id;this.courseName=name;
        this.credit=credit;this.department=department;}
    public int getCourseId()
    {
        return courseId;
    }
     public String getCourseName()
     {
        return courseName;
     } 
     public double getCredit()
     {
        return credit;
     }
      public String getDepartment()
      {
        return department;
    }
    public String toString()
    {return courseId+" - "+courseName;}
}
