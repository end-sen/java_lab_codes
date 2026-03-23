class Pet{
    public static void display(String name){
        System.out.println("Pet name is:" + name);
    }
}

public class GiveName{
    public static void main(String[] args){
        Pet.display("Rachel");
    }
}
