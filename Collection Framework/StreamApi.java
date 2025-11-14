import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamApi {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,3,4,5,6,7,8);
        System.out.println(list);
        Stream<Integer> s1 = list.stream();
        Stream<Integer> s2 = s1.filter(n -> n%2==0);
        Stream<Integer> s3 = s2.map(n -> n*2);

        int sum = s3.reduce(0, (c,e)-> c+e);
        System.out.println(sum);
        // s3.forEach(n -> System.out.print(n + " "));

        int result = list.stream()
                         .filter(n -> n%2==0)
                         .map(n -> n*2)
                         .reduce(0, (c,e) -> c+e);
        System.out.println(result);

    }
}
