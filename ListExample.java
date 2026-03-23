import java.util.*;
public class ListExample{
    public static void main(String [] args){
        ArrayList<String>ararylist = new ArrayList<>();
        LinkedList<String>linkedlist = new LinkedList<>();
        ararylist.add("java");
        ararylist.add("python");
        linkedlist.add("apple");
        linkedlist.add("mango");
        System.out.println("arraylist: "+ararylist);
        System.out.println("linkedlist: "+linkedlist);
        System.out.println("size of arraylist: "+ararylist.size());
        System.out.println("size of linkedlist: "+linkedlist.size()); 
    }
}