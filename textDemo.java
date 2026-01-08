import java.awt.*;
import java.awt.event.*;
class textDemo extends Frame implements TextListener
{
    TextField name,password,t1,t2;
    Label l1,l2;
    public textDemo()
    {
        setLayout(new FlowLayout());
        l1=new Label("enter your name");
        name=new TextField("Name");
        l2=new Label("enter password");
        password=new TextField("Password");
        //password.setEchoChar('*');
        t1=new TextField();
        t2=new TextField();
        add(name);
        add(password);
        add(l1);
        add(l2);
        //add(t1);
        //add(t2);
        name.addTextListener(this);
        password.addTextListener(this);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
                dispose();
            }
        });
        t1.addTextListener(this);
        t2.addTextListener(this);
        setSize(500,500);
        setTitle("TextFeild");
        setVisible(true);
    }
    public void textValueChanged(TextEvent e)
    {
        String s=name.getText();
        t1.setText(s);
        String s1=password.getText();
        t2.setText(s1);
    }
    public static void main(String a[])
    {
        new textDemo();
    }
}