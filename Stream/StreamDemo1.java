import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class StreamDemo1 {
    public static void main(String[] args) {
        //Ways to traverse a collection
        List<String> fruits = List.of("Apple","Mango","Banana");
        System.out.println(fruits);
        //Using traditional for loop
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(fruits.get(i)); 
        }
        //Using enhanced for loop
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        //Using for each
        fruits.forEach(fruit -> System.out.println(fruit));
        fruits.forEach(System.out::println );

        //Creating stream using list
        Stream<String> stream1 = fruits.stream();
        stream1.forEach(System.out::println);

        //Creating stream using set
        Set<String> set1 = new HashSet<>(fruits);
        Stream<String> stream2 = set1.stream();
        stream2.forEach(System.out::println);
    }
    
}
