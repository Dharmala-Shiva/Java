import java.awt.*;
import java.awt.event.*;

class Login extends Frame implements TextListener {
    Label l1, l2, l3;
    TextField t1, t2, t3;
    Button b;

    public Login() {
        l1 = new Label("User");
        l2 = new Label("Password");
        l3 = new Label("Result");
        t1 = new TextField(15);
        t2 = new TextField(15);
        t3 = new TextField(15);
        b=new Button("Login");
        t3.setEditable(false);
        t1.addTextListener(this);
        t2.setEchoChar('*');
        t2.addTextListener(this);
        setLayout(new FlowLayout());
        //FlowLayout f=new FlowLayout
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);
        add(b);
        setSize(500, 500);
        setVisible(true);
    }

    public void textValueChanged(TextEvent e) {
        String s1 = t1.getText();
        String s2 = t2.getText();
        if (s1.equals("Vardhaman") && s2.equals("CSE-2B"))
            t3.setText("valid user");
        else
            t3.setText("invalid user");
    }

    public static void main(String a[]) {
        new Login();
    }
}
