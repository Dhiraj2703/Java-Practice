import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number:");
        // int s = sc.nextInt(); //input int
        // System.out.println("The Number is :"+s);

        System.out.println("Enter the String:");
        String ss = sc.nextLine();
        int count = 1;
        for(int i=0;i<ss.length();i++){
            char ch = ss.charAt(i);
            if(ch==' ') count++;
        }
        System.out.println("The string contains "+count+" words");
    }
}
