import java.io.Serializable;
import java.util.Date;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int studentId;
    private String name, email, phone;
    private Date dateOfBirth;
    public Student(int studentId, String name, String email, String phone, Date dateOfBirth) {
        this.studentId=studentId; this.name=name; this.email=email; this.phone=phone; this.dateOfBirth=new Date(dateOfBirth.getTime());
    }
    public int getStudentId(){return studentId;} public String getName(){return name;} public String getEmail(){return email;} public String getPhone(){return phone;} public Date getDateOfBirth(){return new Date(dateOfBirth.getTime());}
    public void setName(String v){name=v;} public void setEmail(String v){email=v;} public void setPhone(String v){phone=v;} public void setDateOfBirth(Date v){dateOfBirth=new Date(v.getTime());}
    public String toString(){return studentId+" - "+name;}
}
