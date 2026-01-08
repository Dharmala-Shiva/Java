import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
class JTable1 extends JFrame 
{
    JTable j;
    Container c;
    public JTable1()
    {
        c=getContentPane();
        c.setLayout(new FlowLayout());
        setSize(500,500);
        setVisible(true);
        String [][]data={
           { "573","Shiva","CSE","VMEG"},
           {"5C9","Raju","CSM","VMEG"},
           {"548","Jagan","IT","VMEG"},
           {"228","Uday","AIML","VMEG"},
           {"5C2","Anil","CSE","VMEG"},
        };
        String[]head={"Roll.No","Name","Department","College"};
        j=new JTable(data,head);
        j.setBounds(30,40,200,400);
       JScrollPane s=new JScrollPane(j);
        c.add(j);
    }
    public static void main(String a[])
    {
        new JTable1();
    }
}
