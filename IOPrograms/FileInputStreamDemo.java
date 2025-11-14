import java.io.*;

public class FileInputStreamDemo {
    public static void main(String[] args) throws IOException{
        FileInputStream fis = new FileInputStream("pqr.txt");
        BufferedInputStream bis = new BufferedInputStream(fis);
        int size = fis.available();
        byte[] buffer = new byte[size];
        bis.read(buffer);
        String str = new String(buffer); //Converts byte to string
        System.out.println(str);
        bis.close();
        fis.close();
    }
}
