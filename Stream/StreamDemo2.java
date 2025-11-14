import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Product{
    int pid;
    String pname;
    int price;
    public Product(int pid, String pname, int price) {
        this.pid = pid;
        this.pname = pname;
        this.price = price;
    }
    public Product() {}
    public String toString(){
        return pid+" "+pname+" "+price;
    }
}

public class StreamDemo2 {
    public static void main(String[] args) {
        List<Product> list1 = new ArrayList<>();
        for (Product prod : getProducts()) {
            if(prod.price>2000) list1.add(prod);
        }
        list1.forEach(System.out::println);

        //Using stream API
        System.out.println("Using stream API");
        List<Product> list2 = getProducts().stream().filter((prod)->prod.price>2000).collect(Collectors.toList());
        list2.forEach(System.out::println);
    }
    
    private static List<Product> getProducts(){
        List<Product> products = new ArrayList<>();
        products.add(new Product(101,"Monitor",5000));
        products.add(new Product(102,"Mouse",1000));
        products.add(new Product(103,"Printer",10000));
        products.add(new Product(104,"CPU",20000));
        products.add(new Product(105,"Keyboard",800));
        return products;
    }
}
