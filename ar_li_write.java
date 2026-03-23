import java.io.*;
import java.util.*;
public class ar_li_write{
    public static void main(String[] args) throws IOException{
        FileWriter array = new FileWriter("array.txt");
        FileWriter list = new FileWriter("list.txt");
        ArrayList<String>ararylist = new ArrayList<>();
        LinkedList<String>linkedlist = new LinkedList<>();
        ararylist.add("java");
        ararylist.add("python");
        linkedlist.add("apple");
        linkedlist.add("mango");
        array.write(ararylist.toString());
        list.write(linkedlist.toString());
            array.close();
            list.close();
            System.out.println("numbers written into the files");
        }
}