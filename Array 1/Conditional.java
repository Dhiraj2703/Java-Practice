class Conditional {
    public static void main(String[] args) {
        int n = 10;

        if(n%2==0){
            System.out.println("The number "+n+" is even");
        }
        else{
            System.out.println("The number "+n+" is odd");
        }

        String result = n%2==0 ? "Even" : "Odd" ;

        System.out.println(result);
    }
}
