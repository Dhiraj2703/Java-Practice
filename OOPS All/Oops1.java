class Student {
    int roll;
    String name;
    static char div;

    static{
        div = 'A';
    }

    Student(int roll, String name){
        this.roll = roll;
        this.name = name;
    }

    public void show(){
        System.out.println("Roll: "+roll+" Name: "+name);
    }

    public static void show1(){
        System.out.println("Div: "+div);
    }
    
}

public class Oops1 {
    public static void main(String[] args) {
        Student s1 = new Student(1,"Dhiraj");
        Student s2 = new Student(2,"Gargi");

        s1.show();
        s2.show();

        Student.show1();
    }
}
