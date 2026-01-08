class t1 implements Runnable{
    public void run()
    {
        for(int i=0;i<10;i++)
        {
            System.out.println("value of"+i);
            try{
               Thread.sleep(1000);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
    public static void main(String [] a)
    {
        t1 t=new t1();
        Thread td=new Thread(t);
        td.start();
        
    }
}