import java.util.Scanner;
class ArmstrongNumber{
    public static void main(String[] args){
        int n , originalnum , rem ;
        int res = 0 ;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number : ");
        n = scan.nextInt();
        originalnum = n;
        while(n!=0){
            rem = n % 10;
            res+= Math.pow(rem,3);
            n/=10;
        }
        if(res == originalnum){
            System.out.println("It is an Armstrong number");
        }
        else{
            System.out.println("It is not an Armstrong number");
        }
    }
}