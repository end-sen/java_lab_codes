class Wrapper{
    public static void main(String[]args){
        int a = 1111;
        Integer b = a;

        int c = b;
        System.out.println("The primitive value of a is: " + a);
        System.out.println("The wrapper value of b is: " + b);
        System.out.println("The primitive value of c is: " + c);
    }
}