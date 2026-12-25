import javax.swing.*;
import java.awt.*;
public class SerialHomeWindow extends JFrame {
    public SerialHomeWindow(){
        setTitle("Student Management System - Java GUI"); setSize(760,460); setLocationRelativeTo(null);
         setDefaultCloseOperation(EXIT_ON_CLOSE);
        JMenuBar bar=new JMenuBar(); JMenu records=new JMenu("Records"), help=new JMenu("Help");
        menu(records,"Student Management",()->new StudentForm(this)); 
        menu(records,"Course Management",()->new CourseForm(this));
         menu(records,"Enrollment Management",()->new EnrollmentForm(this));
        JMenuItem about=new JMenuItem("About");
         about.addActionListener(e->JOptionPane.showMessageDialog(this,"Student Management System\nJava Swing + Object Serialization")); help.add(about); bar.add(records);bar.add(help);setJMenuBar(bar);
        JPanel p=new JPanel(new GridLayout(2,2,18,18));
        p.setBorder(BorderFactory.createEmptyBorder(45,55,45,55));
        JLabel title=new JLabel("STUDENT MANAGEMENT SYSTEM",SwingConstants.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,22));
        p.add(title);p.add(new JLabel("Manage student, course and enrollment records",SwingConstants.CENTER));
        addButton(p,"Student Form",()->new StudentForm(this));
        addButton(p,"Course Form",()->new CourseForm(this));
        addButton(p,"Enrollment Form",()->new EnrollmentForm(this));add(p,BorderLayout.CENTER);
        setVisible(true); }
    private void menu(JMenu m,String text,Runnable r){JMenuItem i=new JMenuItem(text);
        i.addActionListener(e->r.run());m.add(i);}
    private void addButton(JPanel p,String s,Runnable r){JButton b=new JButton(s);
        b.addActionListener(e->r.run());p.add(b);}
}
