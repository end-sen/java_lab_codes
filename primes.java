public class primes{
    public static void main(String[] args){
        System.out.println("Prime numbers upto 1 to 50:");

        for(int n=1;n<=50;n++){
            int count=0;
            for( i =1; i<=Math.sqrt(n); i++){
                if(n % i == 0)
                {
                    count++;
                }
            }
            if(count==2)
            {
                System.out.println(n + " ");
            }
        }
    }
}                                                    