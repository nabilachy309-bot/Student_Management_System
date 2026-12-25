import java.io.Serializable;
import java.util.Date;

public class Enrollment implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int enrollmentId, studentId, courseId;
     private Date enrollmentDate; 
     private EnrollmentStatus status;
    public Enrollment(int id,int sid,int cid,Date date,EnrollmentStatus status)
    {
        this.enrollmentId=id;this.studentId=sid;this.courseId=cid;
        this.enrollmentDate=new Date(date.getTime());
        this.status=status;
    }
    public int getEnrollmentId()
    {return enrollmentId;}
    public int getStudentId()
    {return studentId;} 
    public int getCourseId()
    {return courseId;}
     public Date getEnrollmentDate()
    {return new Date(enrollmentDate.getTime());} 
    public EnrollmentStatus getStatus()
    {
        return status;
    }
}
