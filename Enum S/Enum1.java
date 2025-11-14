enum Status{
    Running,Pending,Successfull,Failed;
}

public class Enum1 {
    public static void main(String[] args) {
        Status s = Status.Running;
        System.out.println(s);

        Status[] ss = Status.values();

        for(Status S:ss){
            System.out.println(S + " : "+S.ordinal());
        }
    }
}
