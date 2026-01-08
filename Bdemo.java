import java.awt.*;
import java.awt.event.*;
class Bdemo extends Frame implements ActionListener,WindowListener
{
    Button b1,b2,b3,b4;
    public Bdemo()
    {
        setLayout(new FlowLayout());
        b1=new Button("Button1");
        b2=new Button("Button2");
        b3=new Button("Button3");
        b4=new Button("Close");
        b1.setBackground(Color.red);
        b2.setBackground(Color.green);
        b3.setBackground(Color.yellow);
        b4.setBackground(Color.blue);
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        addWindowListener(this);
        setSize(500,500);
        setTitle("BUTTON DEMO");
        setVisible(true);
    }
     public void actionPerformed(ActionEvent e)
     {
        String s=e.getActionCommand();
        if(s.equals("Button1"))
        {
            b2.setEnabled(false);
        }
        if(s.equals("Button2"))
        {
            b2.setEnabled(true);
        }
        if(s.equals("Button3"))
        {
            b3.setEnabled(false);
        }
        if(s.equals("Close"))
        {
           System.exit(0);
           //dispose();
        }
    }
        public void windowIconified(WindowEvent e)
        {
        
        }
        public void windowDeiconified(WindowEvent e)
        {
         
        }
        public void windowOpened(WindowEvent e)
        {
            
        }
        public void windowActivated(WindowEvent e)
        {
            
        }
        public void windowDeactivated(WindowEvent e)
        {
            
        }
        public void windowClosed(WindowEvent e)
        {
           
        }
     public static void main(String ... a)
     {
        new Bdemo();
     }
}