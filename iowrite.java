import java.io.*;
class iowrite {
    public static void main(String[] args) throws FileNotFoundException,IOException {
        FileOutputStream fos=new FileOutputStream("Shiva.txt.txt");
        fos.write(5);
        //System.out.println(data);
        fos.close();
    }
}
