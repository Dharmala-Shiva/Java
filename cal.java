import java.awt.*;
import java.awt.event.*;
class cal extends Frame implements ActionListener
{
    Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b0,bp,bs,bm,bd,bc,be;
    TextField t1;
    String t="0";
    int a=0;
    cal()
    {
        setLayout(new GridLayout(6,3,8,8));
        setTitle("YUKTI");
        Font font = new Font("Arial", Font.PLAIN, 50);
    setFont(font);
     t1=new TextField();
        add(t1);
        //Panel buttonPanel = new Panel();
        b1=new Button("1");
        b2=new Button("2");
        b3=new Button("3");
        b4=new Button("4");
        b5=new Button("5");
        b6=new Button("6");
        b7=new Button("7");
        b8=new Button("8");
        b9=new Button("9");
        b0=new Button("0");
        bp=new Button("+");
        bs=new Button("-");
        bm=new Button("*");
        bd=new Button("/");
        bc=new Button("CE");
        be=new Button("=");
      add(bp);add(bs);add(bm);add(bd);add(bc);
       add(b1);
       add(b2);add(b3);add(b4);add(b5);add(b6);add(b7);add(b8);add(b9);add(be);add(b0);                  
   b1.addActionListener(this);
   b2.addActionListener(this);
   b3.addActionListener(this);
   b4.addActionListener(this);
   b5.addActionListener(this);
   b6.addActionListener(this);
   b7.addActionListener(this);
   b8.addActionListener(this);
   b9.addActionListener(this);
   b0.addActionListener(this);
   bp.addActionListener(this);
   bs.addActionListener(this);
   bm.addActionListener(this);
   bd.addActionListener(this);
   bc.addActionListener(this);
   be.addActionListener(this);

   setSize(500,500);
   setBackground(Color.cyan);
   setVisible(true);
   addWindowListener(new WindowAdapter() {
    public void windowClosing(WindowEvent e)
    {
        dispose();

    }
    
   });
    }
    public void actionPerformed(ActionEvent e)
    {
        String b=e.getActionCommand();
        for(int i=0;i<=9;i++)
        {
        if(b.equals(Integer.toString(i)))
        {
            t1.setText(t1.getText()+i);
        }
        }
        if(b.equals("+")||b.equals("-")||b.equals("*")||b.equals("/"))
        {
            String str1=t1.getText();
            t=b;
            a=Integer.parseInt(str1);
            t1.setText("");
        }
        if(b.equals("="))
        {
            String str2=t1.getText();
            int c=Integer.parseInt(str2);
            int sum=0;
            
            if(t=="+")
            {
                sum=a+c;
                t1.setText(Integer.toString(a)+"+"+Integer.toString(c)+"="+Integer.toString(sum));

            }
            if(t.equals("-"))
            {
                sum=a-c;
                t1.setText(Integer.toString(a)+"+"+Integer.toString(c)+"="+Integer.toString(sum));

            }
            if(t.equals("-"))
            {
                sum=a-c;
                t1.setText(Integer.toString(a)+"+"+Integer.toString(c)+"="+Integer.toString(sum));

            }
            if(t.equals("*"))
            {
                sum=a*c;
                t1.setText(Integer.toString(a)+"+"+Integer.toString(c)+"="+Integer.toString(sum));

            }
            if(t.equals("/"))
            {
                sum=a/c;
                t1.setText(Integer.toString(a)+"+"+Integer.toString(c)+"="+Integer.toString(sum));

            }
            

        }
        if(b.equals("CE"))
            {
                t1.setText("");
            }

        

    }
    public static void main(String[] args) {
        new cal();
    }
}