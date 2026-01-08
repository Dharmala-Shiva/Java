//Methods of threads
class a extends Thread
{
public void run()
{
for(int i=0;i<6;i++)
{
    try
    {
      Thread.sleep(500);  
        
    }
    catch(Exception e)
    {
        
    }
System.out.println("hi");
}
}
}    
 
 class b extends Thread
{
public void run()
{
for(int j=0;j<6;j++)
{
    
    try
    {
      Thread.sleep(500);  
        
    }
    catch(Exception e)
    {
        
    }
System.out.println("hello");
}
}
}    
 
class thread{
public static void main(String [ ] args)
{
a a1=new a();
b b1=new b();
b1.start();
System.out.println(b1.isInterrupted());
try{
a1.join();
b1.join();
Thread.sleep(3000);
}
catch(Exception e)
{
}


b1.setPriority(Thread.MAX_PRIORITY);
System.out.println(b1.getPriority());//10



System.out.println("Bye");
}
}