import java.io.*;

public class FileOutputStreamDemo {
    public static void main(String[] args) throws IOException{
        FileOutputStream fos = new FileOutputStream("pqr.txt");
        BufferedOutputStream bos = new BufferedOutputStream(fos);
        String str = "Hibernate is an ORM framework";
        bos.write(str.getBytes()); //Converts String into bytes
        System.out.println("File Created");
        bos.close();
        fos.close();
    }
}
