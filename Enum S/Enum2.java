enum Laptop{
    Macbook(5000) ,Dell(3500) ,Vivobook(3000) ,Thinkpad(2500);

    private int price;

    private Laptop(){
        price = 2000;
    }

    private Laptop(int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

}

public class Enum2 {
    public static void main(String[] args) {
        Laptop lp[] = Laptop.values();

        for(Laptop l:lp){
            System.out.println(l + " : " + l.getPrice());
        }

        Laptop l = Laptop.Macbook;

        switch (l) {
            case Dell:
                System.out.println("Thats pretty good");
                break;
            case Macbook:
                System.out.println("Overrated af");
                break;
            case Vivobook:
                System.out.println("Perfect to the detail");
                break;
            case Thinkpad:
                System.out.println("Dogshit");
                break;
        }
        
    }
}
