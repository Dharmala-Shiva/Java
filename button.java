import java.awt.*;
import java.awt.event.*;

public class button extends Frame implements ActionListener, WindowListener {
    Button b1, b2, b3, b4;

    public button() {
        setLayout(new FlowLayout());
        b1 = new Button("BUTTON1");
        b2 = new Button("BUTTON2");
        b3 = new Button("BUTTON3");
        b4 = new Button("BUTTON4");
        b1.setForeground(Color.red);
        b2.setForeground(Color.green);
        b3.setForeground(Color.blue);
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        addWindowListener(this);
        setVisible(true);
        setTitle("CLOSING DEMO");
        setSize(500, 500);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if (s.equals("BUTTON1")) {
            b1.setEnabled(true);
            setBackground(Color.red);
        } else if (s.equals("BUTTON2")) {
            b2.setEnabled(true);
            setBackground(Color.green);
           // b3.setVisible(true);
        } else if (s.equals("BUTTON3")) {
            b3.setEnabled(true);
            setBackground(Color.blue);
        } else if (s.equals("BUTTON4")) {
           
            dispose();
        } 
    }

    void WindowsOpened(WindowEvent e) {
    }

    void WindowDeactivated(WindowEvent e) {
    }

    void WindowClosed(WindowEvent e) {
         dispose();
    }

    void WindowClosing(WindowEvent e) {
        dispose();
    }

    void WindowActivated(WindowEvent e) {
    }

    void WindowIconified(WindowEvent e) {
    }

    void WindowDeiconified(WindowEvent e) {
    }

    public static void main(String... args) {
        new button();
    }

    @Override
    public void windowOpened(WindowEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'windowOpened'");
    }

    @Override
    public void windowClosing(WindowEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'windowClosing'");
    }

    @Override
    public void windowClosed(WindowEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'windowClosed'");
    }

    @Override
    public void windowIconified(WindowEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'windowIconified'");
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'windowDeiconified'");
    }

    @Override
    public void windowActivated(WindowEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'windowActivated'");
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'windowDeactivated'");
    }

    
}