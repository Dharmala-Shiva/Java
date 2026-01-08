import java.awt.*;
import javax.swing.*;
public class JTFDemo extends JFrame
{
    public JTFDemo()
    {
        JTabbedPane jt=new JTabbedPane();
        jt.add("THEATRE",new CPanel());
        jt.add("PARK",new FPanel());
        jt.add("COLLEGE",new VPanel());
       getContentPane(). add(jt);
        setSize(500,500);
        setVisible(true);
    }
    public static void main(String a[])
    {
        new JTFDemo();
    }

}
class CPanel extends JPanel
{
    public CPanel()
    {
        JCheckBox cb1=new JCheckBox("SANDHYA");
        JCheckBox cb2=new JCheckBox("IMAX");
        JCheckBox cb3=new JCheckBox("AVD");
        add(cb1);
        add(cb2);
        add(cb3);
    }
}
class FPanel extends JPanel
{
    public FPanel ()
    {
        JComboBox j=new JComboBox();
        j.addItem("NEHRU ZOOLOGICAL");
        j.addItem("ORR PARK");
        j.addItem("ESCAPE PARK");
        add(j);
    }
}
class VPanel extends JPanel
{
    public VPanel() 
    {
        JButton b1=new JButton("VMEG");
        JButton b2=new JButton("TSRJC");
        JButton b3=new JButton("TSRS");
        add(b1);
        add(b2);
        add(b3);
    }
    
}