/*public class Nptel extends Thread{

    public void run()
    {
        System.out.println("running");
    }
    public static void main(String[] args) {
       // Runnable n=new Nptel();
        Thread t=new Thread();
        t.start();
    }
}
*/
public class Nptel extends Thread{
    public static void main(String[] args) {
        Thread t=Thread.currentThread();
        System.out.println(activeCount());
    }
}
