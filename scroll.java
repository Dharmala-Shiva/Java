import java.awt.*;
import java.awt.event.*;
import java.util.Scanner;
public class scroll extends Frame implements AdjustmentListener
{
    Scrollbar s1,s2,s3;
    public scroll()
    {
        setLayout(new BorderLayout());
        s1=new Scrollbar(Scrollbar.HORIZONTAL,0,10,0,255);
        s2=new Scrollbar(Scrollbar.VERTICAL,0,10,0,225);
        s3=new Scrollbar(Scrollbar.VERTICAL,0,10,0,225);
        s1.addAdjustmentListener(this);
        s2.addAdjustmentListener(this);
        s3.addAdjustmentListener(this);
        add(s1,BorderLayout.SOUTH);
        add(s2,BorderLayout.EAST);
        add(s3,BorderLayout.WEST);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
        setSize(500,500);
        setTitle("SCROLLBAR");
        setVisible(true);
    }
    public void adjustmentValueChanged(AdjustmentEvent e)
    {
        int x=s1.getValue();
        int y=s2.getValue();
        int z=s3.getValue();
        Color c=new Color(x,y,z);
        setBackground(c);
    }
    public static void main(String a[])
    {
        new scroll();
    }
}
