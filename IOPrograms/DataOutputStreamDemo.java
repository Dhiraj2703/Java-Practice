import java.io.*;

public class DataOutputStreamDemo {
    public static void main(String[] args) throws IOException{
        FileOutputStream fos = new FileOutputStream("test.txt");
        DataOutputStream dos = new DataOutputStream(fos);
        dos.writeUTF("Welcome Dhiraj"); //Unified test format
        dos.writeInt(25);
        dos.writeDouble(53.5);
        System.out.println("File Created");
        dos.close();
        fos.close();
    }
}
