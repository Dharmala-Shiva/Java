import java.awt.*;
import java.awt.event.*;
class TDemo extends Frame implements TextListener
{
    TextArea t1,t2;
    public TDemo()
    {
        BorderLayout b=new BorderLayout();
        setLayout(b);
        t1=new TextArea(10,20);
        t2=new TextArea(10,20);
        t1.addTextListener(this);
        t2.setEditable(false);
        add(t1,BorderLayout.WEST);
        add(t2,BorderLayout.EAST);
        setSize(500,500);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
                dispose();
            }
        });
    }
    public void textValueChanged(TextEvent e)
    {
        String s=t1.getText();
          t2.setText(s);
    }
    public static void main(String a[])
    {
         new TDemo();
    }
}