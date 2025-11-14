@FunctionalInterface
interface X{
    int add(int i,int j);
}

public class Lambda {
    public static void main(String[] args) {
        X obj = (i,j)->i+j;

        System.out.println(obj.add(5, 6));
    }
}
