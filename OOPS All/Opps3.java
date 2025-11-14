class A{
    public A(){
        System.out.println("in A");
    }
    public A(int n){
        System.out.println("in A int");
    }
}

class B extends A{
    public B(){
        super(5);
        System.out.println("in B");
    }
    public B(int n){
        this();
        System.out.println("in B int");
    }
}

public class Opps3 {
    public static void main(String[] args) {
        B obj1 = new B();
        System.out.println();
        B obj2 = new B(5);
    }
}
