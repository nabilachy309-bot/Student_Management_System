import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;import java.util.Date;
import java.util.List;
public class CourseForm extends JFrame {
 private final List<Course> data=FileStore.load("courses.dat");
 private final DefaultTableModel model=FormUtil.model("ID","Course Name","Credit","Department");
 private final JTextField id=
 new JTextField(),name=new JTextField(),credit=new JTextField(),department=new JTextField();
 public CourseForm(JFrame parent){setTitle("Course Management");setSize(850,540);
 setLocationRelativeTo(parent);JPanel f=FormUtil.fields();f.add(new JLabel("Course ID"));
 f.add(id);f.add(new JLabel("Course Name"));f.add(name);f.add(new JLabel("Credit"));f.add(credit);
 f.add(new JLabel("Department"));f.add(department);
 JButton add=new JButton("Add"),del=new JButton("Delete Selected");f.add(add);f.add(del);
 add(f,BorderLayout.NORTH);add(FormUtil.table(model));add.addActionListener(e->save());
 del.addActionListener(e->delete());refresh();setVisible(true);}
 private void save(){try{int n=Integer.parseInt(id.getText().trim());
    double c=Double.parseDouble(credit.getText().trim());
    if(name.getText().isBlank()||department.getText().isBlank())throw new IllegalArgumentException("Complete all fields");
    if(data.stream().anyMatch(x->x.getCourseId()==n))throw new IllegalArgumentException("Course ID already exists");data.add(new Course(n,name.getText().trim(),c,department.getText().trim()));FileStore.save("courses.dat",data);refresh();id.setText("");name.setText("");credit.setText("");department.setText("");FormUtil.msg(this,"Course saved.");}catch(Exception ex){FormUtil.msg(this,ex.getMessage());}}
 private void delete(){JTable t=(JTable)((JScrollPane)getContentPane().getComponent(1)).getViewport().getView();
    int r=t.getSelectedRow();if(r<0)return;int key=(int)model.getValueAt(r,0);
    data.removeIf(x->x.getCourseId()==key);FileStore.save("courses.dat",data);refresh();}
 private void refresh(){model.setRowCount(0);
    for(Course c:data)model.addRow(new Object[]{c.getCourseId(),c.getCourseName(),c.getCredit(),c.getDepartment()
    });}
}
