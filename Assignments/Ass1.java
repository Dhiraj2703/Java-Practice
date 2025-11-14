import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class InputException extends Exception{
    InputException(String s){
        super(s);
    }
}

public class Ass1 {

    public static int checkSubSequence(String parent,String child,int parentIdx,int childIdx){
        while(parentIdx<parent.length() && childIdx<child.length()){
            if(child.charAt(childIdx)==parent.charAt(parentIdx)) childIdx++;
            parentIdx++;
        }
        return childIdx;
    }

    public static void printChars(String child,Map<Character,Integer> map,int start,int end){
        for(int k=start;k<end;k++){
            if(map.get(child.charAt(k))!=0){
                System.out.println(child.charAt(k)+"-> Freq:"+map.get(child.charAt(k)));
                map.put(child.charAt(k), 0);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter the parent String:");
            String parent = sc.nextLine();
            System.out.println("Enter the child String:");
            String child = sc.next();

            if (parent == null || child == null || parent.isEmpty() || child.isEmpty()) {
                throw new InputException("Input strings should not be empty.");
            }else if(child.length()>parent.length()){
                throw new InputException("Child string should be smaller than parent string.");
            }

            Map<Character,Integer> map = new HashMap<>();
            for(char c:child.toCharArray()){
                map.put(c,map.getOrDefault(c,0)+1); //Storing freq of each char in child
            }
            String revChild = new StringBuilder(child).reverse().toString();// to reverse child string

            int parentIdx = 0, childIdx = 0;

            int normalIdx = checkSubSequence(parent, child, parentIdx, childIdx);
            int revIdx = checkSubSequence(parent, revChild, parentIdx, childIdx);

            boolean normalSubSeq = normalIdx==child.length(); //To check for normal string
            boolean reverseSubSeq = revIdx==child.length();//To check for reverse string
            System.out.println();
            boolean isSubSeq = normalSubSeq || reverseSubSeq; 
            System.out.println("Output:"+ isSubSeq);

            childIdx = normalIdx > revIdx ? normalIdx : revIdx ;// Assign the greater of normal and reverse index to child index

            System.out.println("Characters Found:");
            if(childIdx==0) System.out.println("None");
            else printChars(child, map, 0, childIdx);

            System.out.println("Characters Missed:");
            if(childIdx==child.length()) System.out.println("None");
            else printChars(child, map, childIdx, child.length());
        }
        catch(InputException e){
            System.out.println("Error:- " + e);
        }

    }
}
