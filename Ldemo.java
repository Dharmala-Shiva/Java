import java.awt.*;
import java.awt.event.*;
class Ldemo extends Frame implements ItemListener
{
    Label l1;
    List l;
    public Ldemo()
    {
        l1=new Label("list");
        l=new List(5,true);
        setLayout(new FlowLayout());
        setVisible(true);
        setSize(500,500);
        l.add("charminar");
        l.add("tank bund");
        l.add(" birla");
        l.add(" delhi");
        l.add("fort");
        add(l1);
        add(l);
        l.addItemListener(this);

    }
    public void itemStateChanged(ItemEvent e)
    {
        repaint();
    }
    public void paint(Graphics g)
    {
        String p[]=l.getSelectedItems();
        int y=100;
        for(int i=0;i<p.length;i++,y=y+25)
        {
            g.drawString(p[i],100,y);
        }

    }
    public static void main(String[] args) {
        new Ldemo();
    }
}