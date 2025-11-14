class Outer{
    int n;
    public void show(){
        System.out.println("Inside Outer class");
    }

    class Inner{
        public void show1(){
            System.out.println("Inside Inner Class");
        }
    }

    static class Inner1{
        public void show2(){
            System.out.println("Inside Static Inner Class");
        }
    }
}

public class Oops4 {
    public static void main(String[] args) {
        Outer obj = new Outer(){ //Anynomous Inner class
            public void show(){
                System.out.println("Inside New Outer class");
            }
        };
        obj.show();

        Outer.Inner obj1= obj.new Inner(); 
        obj1.show1();

        Outer.Inner1 obj2 = new Outer.Inner1();
        obj2.show2();


    }
}
