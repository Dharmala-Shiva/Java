import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MyJTable extends JFrame {
    JTable1 jTable;
    Container c;

    public MyJTable() {
        c = getContentPane();
        c.setLayout(new FlowLayout());
        setSize(500, 500);
        setVisible(true);
        setTitle(getTitle());

        String[][] data = {
                {"573", "Shiva", "CSE", "VMEG"},
                {"5C9", "Raju", "CSM", "VMEG"},
                {"548", "Jagan", "IT", "VMEG"},
                {"228", "Uday", "AIML", "VMEG"},
                {"5C2", "Anil", "CSE", "VMEG"},
        };
        String[] head = {"Roll.No", "Name", "Department", "College"};

        DefaultTableModel model = new DefaultTableModel(data, head);
        jTable = new JTable1(model);

        JScrollPane s = new JScrollPane(jTable);
        c.add(s);
    }

    public static void main(String[] args) {
        new MyJTable();
    }
}
