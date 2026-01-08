import java.io.*;
class io {
    public static void main(String[] args) throws FileNotFoundException,IOException
    {
        FileInputStream fis=new FileInputStream("Shiva.txt.txt");
        int data,c=0;
        while((data=fis.read())!=-1)
        {
            System.out.println("data : "+data +"   " +(char)data);
            c++;
        }
        System.out.println("No.of words"+c);
        fis.close();
    }
}
