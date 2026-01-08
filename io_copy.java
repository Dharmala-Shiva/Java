import java.io.*;
class io_copy {
    public static void main(String[] args) throws FileNotFoundException,IOException{
        FileInputStream fis=new FileInputStream("string.java");
        FileOutputStream fos=new FileOutputStream("Shiva.txt.txt");
        int data;
        while((data=fis.read())!=-1)
        fos.write(data);
        fis.close();
    }
}
