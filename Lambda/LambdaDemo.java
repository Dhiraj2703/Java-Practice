@FunctionalInterface
interface Phone{
    void call(int num);
}

class Samgsung implements Phone{
    @Override
    public void call(int num) {
        System.out.println("Calling");
    } 
}

public class LambdaDemo {
    public static void main(String[] args) {
        /*  Method 1- Creating a class that implements Functional Interface
        Phone p = new Samgsung();
        p.call();
        */

        /*
        Method 2- Creating anonymous class
        Phone p = new Phone(){
            public void call(){
                System.out.println("Calling");
            }
        };
         */

        /* Method 3-Using Lambda expression
        Phone p = ()-> {
            System.out.println("Calling");
        };
        */

        Phone p = (int num) -> System.out.println("Calling to "+num);
        p.call(12345);
        
    }
}
