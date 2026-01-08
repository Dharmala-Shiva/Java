import java.awt.*;
import java.awt.event.*;
class Cdemo extends Frame implements ItemListener
{
    Checkbox c1,c2,c3;
    CheckboxGroup cbg;
    public Cdemo()
    {
        //setBackground(Color.white);
        cbg=new CheckboxGroup();
        setLayout(new FlowLayout());
        setTitle("check box example");
        setVisible(true);
        setSize(500,500);
        c1=new Checkbox("red",cbg,false);
        c2=new Checkbox("green",cbg,true);
        c3=new Checkbox("blue",cbg,false);
        c1.addItemListener(this);
        c2.addItemListener(this);
        c3.addItemListener(this);
        add(c1);
        add(c2);
        add(c3);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
            System.exit(0);}
        });
    }
    public void itemStateChanged(ItemEvent e)
    {
    
     
        if(c1.getState()==true)
        {
            setBackground(Color.red);
        }
        else if(c2.getState())
        {
            setBackground(Color.green);
        }
        else if(c3.getState())
        {
            setBackground(Color.blue);
        }
    }
    public static void main(String[] args) {
        new Cdemo();
    }
}