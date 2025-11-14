import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sort {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Dhiraj");
        list.add("Uday");
        list.add("Joe");
        list.add("William");
        System.out.println(list);
        
        Comparator<String> cmp = new Comparator<String>() {
            public int compare(String s1,String s2){
                if(s1.length()>s2.length()){
                    return 1;
                }
                else{
                    return -1;
                }
            }
        };

        Collections.sort(list, cmp);
        System.out.println("Sorted in the order of length of string:");
        System.out.println(list);
    }
}
