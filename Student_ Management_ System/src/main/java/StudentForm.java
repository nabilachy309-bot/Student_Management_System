import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.util.List;
public class StudentForm extends JFrame {
 private final List<Student> data=FileStore.load("students.dat"); 
 private final DefaultTableModel model=FormUtil.model("ID","Name","Email","Phone","Date of Birth");
 private final JTextField id=new JTextField(),name=new JTextField(),email=new JTextField(),phone=new JTextField(); 
 private final JSpinner dob=FormUtil.datePicker();
 public StudentForm(JFrame parent){setTitle("Student Management");setSize(850,560);setLocationRelativeTo(parent);
 JPanel f=FormUtil.fields();f.add(new JLabel("Student ID"));f.add(id);
 f.add(new JLabel("Name"));f.add(name);f.add(new JLabel("Email"));f.add(email);
 f.add(new JLabel("Phone"));f.add(phone);f.add(new JLabel("Date of Birth"));
 f.add(dob);JButton add=new JButton("Add"),del=new JButton("Delete Selected");
 f.add(add);f.add(del);add(f,BorderLayout.NORTH);add(FormUtil.table(model),BorderLayout.CENTER);
 add.addActionListener(e->save());del.addActionListener(e->delete());refresh();setVisible(true);}
 private void save(){try{int n=Integer.parseInt(id.getText().trim());
 if(name.getText().isBlank())throw new IllegalArgumentException("Enter student name");
    if(data.stream().anyMatch(x->x.getStudentId()==n))throw new IllegalArgumentException("Student ID already exists");
    data.add(new Student(n,name.getText().trim(),email.getText().trim(),phone.getText().trim(),(Date)dob.getValue()));
    FileStore.save("students.dat",data);refresh();id.setText("");name.setText("");email.setText("");
    phone.setText("");FormUtil.msg(this,"Student saved.");}catch(Exception ex){FormUtil.msg(this,ex.getMessage());}}
 private void delete(){
    int r=((JTable)((JScrollPane)getContentPane().getComponent(1)).getViewport().getView()).getSelectedRow();
    if(r<0)return;int key=(int)model.getValueAt(r,0);data.removeIf(x->x.getStudentId()==key);
    FileStore.save("students.dat",data);refresh();}
 private void refresh(){model.setRowCount(0);
    for(Student s:data)model.addRow
    (new Object[]{s.getStudentId(),s.getName(),s.getEmail(),s.getPhone(),FormUtil.date(s.getDateOfBirth())});}
}
