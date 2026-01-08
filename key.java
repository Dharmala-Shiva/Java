import java.awt.*;
import java.awt.event.*;
public class key extends Frame implements KeyListener
{
public key()
{
    addKeyListener(this);
    setTitle("Key Events Demo");
    setSize(500,500);
    setVisible(true);
}
public void keyPressed(KeyEvent e)
{
 
 char ch=e.getKeyChar();
    if(ch=='r'||ch=='R')
    {
        setBackground(Color.red);
    }
    if(ch=='g'||ch=='G')
    {
        setBackground(Color.green);
    }
    if(ch=='b'||ch=='B')
    {
        setBackground(Color.blue);
    }
}
public void keyReleased(KeyEvent e)
{
    
}
public void keyTyped(KeyEvent e)
{
    
}

public static void main(String [] args)
{
    new key();
}
}

