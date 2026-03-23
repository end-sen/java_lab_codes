import java.io.*;
public class exception{
    public static void main(String[] args){
        try{
            int a = 10, b = 0;
            int res = a / b;  //arithmetic exception
            int[] num = {1,2,3};

            System.out.println(num[5]);  //arrayoutofbound exception

            String str = "abcd";
            int x = Integer.parseInt(str);   //number formate exception

            FileReader file = new FileReader("test.txt"); //file not found exception

        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic error: " + e.getMessage());
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bounds: " + e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println("Invalid number format: " + e.getMessage());
        }
        catch(FileNotFoundException e){
            System.out.println("File not found: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("An unexpected error has occured: "+e.getMessage());
        }

        System.out.println("Program continues after handling exceptions.");
    }
}

