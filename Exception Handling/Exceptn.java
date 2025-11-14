class MyException extends Exception{
    MyException(String S){
        super(S);
    }
}

public class Exceptn {
    public static void main(String[] args) {
        int i = 2;
        int j = 0;
        try {
            j = 5/i;
            throw new MyException("This is my custom exception");
        } catch(MyException e){
            System.out.println("5/i = "+j);
            System.out.println(e);
        } catch (Exception e) {
            System.out.println("Something went wrong :"+ e);
        }
    }
}
