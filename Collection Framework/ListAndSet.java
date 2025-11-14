import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ListAndSet {
    public static void main(String[] args) {
        
        Collection<Integer> arr = new ArrayList<>(); //Unindexed array
        arr.add(5);
        arr.add(6);
        arr.add(7);
        arr.add(8);
        for(int n:arr){
            System.out.print(n + " ");
        }

        System.out.println();
        List<Integer> nums = new ArrayList<>();//Indexed array
        nums.add(5);
        nums.add(6);
        nums.add(7);
        nums.add(8);
        for(int i=0;i<nums.size();i++){
            System.out.print(nums.get(i) + " ");
        }

        System.out.println();
        Set<Integer> set = new HashSet<>(); //unique elements in unsorted order
        set.add(55);
        set.add(44);
        set.add(33);
        set.add(22);
        set.add(55);
        for(int n:set){
            System.out.print(n + " ");
        }
        
        System.out.println();
        Set<Integer> set2 = new TreeSet<>(); //unique elements in sorted order
        set2.add(44);
        set2.add(55);
        set2.add(33);
        set2.add(22);
        set2.add(55);
        System.out.println("Traversing using iterator:-");
        Iterator<Integer> itr = set2.iterator();
        while (itr.hasNext()) {
            System.out.print(itr.next()+" ");
        }
    }
}
