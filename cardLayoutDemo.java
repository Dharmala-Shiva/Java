import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class cardLayoutDemo extends JFrame implements ActionListener
{
    Container c;
    JButton b1,b2,b3;
    CardLayout cd;
    public cardLayoutDemo()
    {
         c=getContentPane();
         b1=new JButton("vardhaman");
         b2=new JButton("CSE-2B");
         b3=new JButton("shiva");
         cd=new CardLayout();
         c.setLayout(cd);
         b1.addActionListener(this);
         b2.addActionListener(this);
         b3.addActionListener(this);
         c.add("a",b1);
         c.add("b",b2);
         c.add("c",b3);
         setSize(500,500);
         setTitle("CARDLAYOUT");
         setVisible(true);
         setDefaultCloseOperation(ABORT);
    }
    public void actionPerformed(ActionEvent e)
    {
        cd.next(c);
    }
    public static void main(String ar[])
    {
        new cardLayoutDemo();
    }
}
