import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;import java.text.SimpleDateFormat;
import java.util.Date;
final class FormUtil {
 static JSpinner datePicker(){JSpinner s=new JSpinner(new SpinnerDateModel());
    s.setEditor(new JSpinner.DateEditor(s,"yyyy-MM-dd"));return s;}
 static DefaultTableModel model(String...cols){return new DefaultTableModel(cols,0)
    {public boolean isCellEditable(int r,int c){return false;
    }
};
}
 static JScrollPane table(DefaultTableModel m)
 {
    JTable t=new JTable(m);
    t.setRowHeight(24);return new JScrollPane(t);}
 static JPanel fields()
 {
    JPanel p=new JPanel(new GridLayout(0,2,8,8));
    p.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));return p;}
 static void msg(Component c,String s)
 {
    JOptionPane.showMessageDialog(c,s);}
 static String date(Date d)
 {return new SimpleDateFormat("yyyy-MM-dd").format(d);}
}
