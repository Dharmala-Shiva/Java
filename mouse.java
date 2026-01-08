import java.awt.*;
import java.awt.event.*;
public class mouse extends Frame implements MouseListener,MouseMotionListener
{
    int x=0,y=0;
    String msg="";
public mouse()
{
    addMouseListener(this);
    addMouseMotionListener(this);
    setTitle("Mouse Events Demo");
    setSize(500,500);
    setVisible(true);
}
public void mouseEntered(MouseEvent e)
{
   msg="mouse entered";
   x=e.getX();
   y=e.getY();
   repaint();
}
public void paint(Graphics g)
{
    //g.setBackground();
    g.drawString(msg+x+""+y+""+ 100,120, x);
}
public void mouseExited(MouseEvent e)
{
    msg="mouse entered";
   x=e.getX();
   y=e.getY();
   repaint();
    setBackground(Color.green);
}
public void mouseReleased(MouseEvent e)
{
    
    msg="mouse entered";
   x=e.getX();
   y=e.getY();
   repaint();setBackground(Color.blue);
}
public void mouseClicked(MouseEvent e)
{
    
    setBackground(Color.cyan);
}
public void mousePressed(MouseEvent e)
{
    setBackground(Color.yellow);
}
public void mouseMoved(MouseEvent e)
{
    setBackground(Color.black);
}
public void mouseDragged(MouseEvent e)
{
    setBackground(Color.white);
}
public static void main(String [] args)
{
    new mouse();
}
}