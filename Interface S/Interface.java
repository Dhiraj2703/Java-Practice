interface A{
    int age = 22;
    void show();
}

interface X extends A{
    void show1();
}

class B implements A,X{
    public void show(){
        System.out.println("Inside B");
    }

    public void show1(){
        System.out.println("Inside BB");
    }
}

public class Interface {
    public static void main(String[] args) {
        A obj1 = new B();
        X obj2 = new B();
        obj1.show();
        obj2.show1();
    }
}
