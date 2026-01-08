import java.awt.*;
import java.awt.event.*;
class calculator extends Frame implements ActionListener,WindowListener
{
 TextField t1;
 Button b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,ba,bs,bm,bd,be,bmd,C;
 int a,b;
 String s1="",s2;
 public calculator()
 {
  GridLayout g=new GridLayout(5,4,8,8);
  setLayout(g);
  t1=new TextField(15);
  t1.setEditable(false);
  b0=new Button("0");
  b1=new Button("1");
  b2=new Button("2");
  b3=new Button("3");
  b4=new Button("4");
  b5=new Button("5");
  b6=new Button("6");
  b7=new Button("7");
  b8=new Button("8");
  b9=new Button("9");
  ba=new Button("+");
  bs=new Button("-");
  bm=new Button("*");
  bd=new Button("/");
  bmd=new Button("%");
  be=new Button("=");
  C=new Button("C");
  add(t1);
  add(b7);
  add(b8);
  add(b9);
  add(b4);
  add(b5);
  add(b6);
  add(bm);
  add(b1);
  add(b2);
  add(b3);
  add(bs);
  add(b0);
  add(be);
  add(ba);
  add(bd);
  add(C);
  add(bmd);
  b0.addActionListener(this);
  b1.addActionListener(this);
  b2.addActionListener(this);
  b3.addActionListener(this);
  b4.addActionListener(this);
  b5.addActionListener(this);
  b6.addActionListener(this);
  b7.addActionListener(this);
  b8.addActionListener(this);
  b9.addActionListener(this);
  ba.addActionListener(this);
  bs.addActionListener(this);
  bm.addActionListener(this);
  bd.addActionListener(this);
  be.addActionListener(this);
  bmd.addActionListener(this);
  C.addActionListener(this);
  addWindowListener(this);
  setSize(350,350);
  setTitle("Calculator");
  setVisible(true);
 }
 public void actionPerformed(ActionEvent e)
 { 
  String str=e.getActionCommand();
  if(str.equals("+")||str.equals("-")||str.equals("*")||str.equals("/")||str.equals("%"))
  {
   String str1=t1.getText();
   //t1.setText(str1);
   s2=str;
   a=Integer.parseInt(str1);
   s1="";
  }
  else if(str.equals("="))
  {
   String str2=t1.getText();
   b=Integer.parseInt(str2);
   int ans=0;
   if(s2=="+")
    ans=a+b;
   else if(s2=="-")
    ans=a-b;
   else if(s2=="/")
    ans=a/b;
   else if(s2=="%")
    ans=a%b;
   else if(s2=="*")
    ans=a*b;
   else 
    ans=0;
   t1.setText(""+ans);
   s1="";
  }
  else if(str=="C")
  {
   t1.setText("");
  }
  else
  {
   s1+=str;
   t1.setText(""+s1);
  }
 }
 public void windowClosing(WindowEvent e)
 {
  dispose();
 }
 public void windowClosed(WindowEvent e) {}
 public void windowActivated(WindowEvent e){}
 public void windowDeactivated(WindowEvent e){}
 public void windowIconified(WindowEvent e){}
 public void windowDeiconified(WindowEvent e){}
 public void windowOpened(WindowEvent e){}
 public static void main(String[]args)
 {
  new calculator();
 }
}