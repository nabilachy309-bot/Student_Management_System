import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.util.List;
public class EnrollmentForm extends JFrame {
 private final List<Student> students=FileStore.load("students.dat");
 private final List<Course> courses=FileStore.load("courses.dat");
 private final List<Enrollment> data=FileStore.load("enrollments.dat");
 private final DefaultTableModel model=FormUtil.model("Enrollment ID","Student ID","Course ID","Enrollment Date","Status");
 private final JTextField id=new JTextField();
 private final JComboBox<Student> student=new JComboBox<>(students.toArray(new Student[0]));
 private final JComboBox<Course> course=new JComboBox<>(courses.toArray(new Course[0]));
 private final JSpinner date=FormUtil.datePicker();
 private final JRadioButton active=new JRadioButton("Active",true),completed=new JRadioButton("Completed"),cancelled=new JRadioButton("Cancelled");
 public EnrollmentForm(JFrame parent){setTitle("Enrollment Management");
 setSize(900,570);setLocationRelativeTo(parent);JPanel f=FormUtil.fields();ButtonGroup group=new ButtonGroup();
 group.add(active);group.add(completed);group.add(cancelled);JPanel radios=new JPanel();radios.add(active);
 radios.add(completed);radios.add(cancelled);f.add(new JLabel("Enrollment ID"));f.add(id)
 ;f.add(new JLabel("Student"));f.add(student);f.add(new JLabel("Course"));f.add(course);
 f.add(new JLabel("Enrollment Date"));f.add(date);f.add(new JLabel("Status (Enum)"));f.add(radios);
 JButton add=new JButton("Enroll"),del=new JButton("Delete Selected");f.add(add);f.add(del);add(f,BorderLayout.NORTH);add(FormUtil.table(model));add.addActionListener(e->save());del.addActionListener(e->delete());refresh();setVisible(true);}
 private void save(){try{int n=Integer.parseInt(id.getText().trim());Student s=(Student)student.getSelectedItem();Course c=(Course)course.getSelectedItem();if(s==null||c==null)throw new IllegalArgumentException("Add at least one student and one course first");if(data.stream().anyMatch(x->x.getEnrollmentId()==n))throw new IllegalArgumentException("Enrollment ID already exists");EnrollmentStatus status=active.isSelected()?EnrollmentStatus.ACTIVE:completed.isSelected()?EnrollmentStatus.COMPLETED:EnrollmentStatus.CANCELLED;data.add(new Enrollment(n,s.getStudentId(),c.getCourseId(),(Date)date.getValue(),status));FileStore.save("enrollments.dat",data);refresh();id.setText("");FormUtil.msg(this,"Enrollment saved.");}catch(Exception ex){FormUtil.msg(this,ex.getMessage());}}
 private void delete(){JTable t=(JTable)((JScrollPane)getContentPane().getComponent(1)).getViewport().getView();
    int r=t.getSelectedRow();if(r<0)return;int key=(int)model.getValueAt(r,0);data.removeIf(x->x.getEnrollmentId()==key);FileStore.save("enrollments.dat",data);refresh();}
 private void refresh(){model.setRowCount(0);for(Enrollment e:data)model.addRow(new Object[]{e.getEnrollmentId(),e.getStudentId(),e.getCourseId(),FormUtil.date(e.getEnrollmentDate()),e.getStatus()});}
}
