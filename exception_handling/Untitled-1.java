import java.io.*;



    public static void main(String[] args){
        try{
            int age = 16;

            int a = 10/2;
            checkAge(Age);

        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic exception: " + e.getMessage());
        }
        catch(InvalidAgeException e){
            System.out.println("Invalid age exception: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("An unexpected error has occurred: " + e.getMessage());
        }
    }
}