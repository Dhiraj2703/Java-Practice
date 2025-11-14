import java.util.HashMap;
import java.util.Map;

public class Maps {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("Dhiraj", 9);
        map.put("Aniket", 6);
        map.put("Ram", 5);
        map.put("Sharad", 8);
        map.put("Sushil", 7);

        for(String key:map.keySet()){
            System.out.println(key+":"+map.get(key));
        }
    }
}
