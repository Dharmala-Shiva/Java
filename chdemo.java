import java.awt.*;
import java.awt.event.*;
class chdemo extends Frame implements ItemListener
{
    Choice mobiles,laptop;
    Label l;
    String s,s1;
    public chdemo()
    {
        setLayout(new FlowLayout());
        mobiles=new Choice();
        laptop=new Choice();
        l=new Label("enter your choice");
        mobiles.add("mobiles");
        mobiles.add("IPhone");
        mobiles.add("Oneplus");
        mobiles.add("Realme");
        mobiles.add("Redmi");
        laptop.add("Dell");
        laptop.add("HP");
        laptop.add("MAC");
        laptop.add("Honor");
        add(l);
        add(mobiles);
        add(laptop);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
                dispose();
            }
        });
        mobiles.addItemListener(this);
        laptop.addItemListener(this);
        setSize(500,500);
        setTitle("CHOICE DEMO");
        setVisible(true);
        setBackground(Color.cyan);
    }
    public void itemStateChanged(ItemEvent e)
    {
        repaint();
    }
    public void paint(Graphics g)
    {
        s=mobiles.getSelectedItem();
        g.drawString(s,100,120);
        
        s1=laptop.getSelectedItem();
        g.drawString(s1,100,150);

    }
    public static void main(String a[])
    {
        new chdemo();
    }
    
}
