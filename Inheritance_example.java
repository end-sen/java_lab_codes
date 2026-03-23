class AB{
    int a;
    int b;
    int sum;

    AB(int a , int b){
        this.a = a;
        this.b = b;
        this.sum = a+b;
    }

    void display1(){
        System.out.println("The value of a is: " + a);
        System.out.println("The value of b is: " + b);
        System.out.println("The sum of a and b is: " + sum);
    }
}
class BC extends AB{
    int c;
    int new_sum;
    int diff;

    BC(int a , int b ,int c){
        super(a, b);
        this.c = c;
        this.new_sum = a + b+ c;
        this.diff = new_sum - sum;
    }

    void display2(){
        System.out.println("The value of c is : " + c);
        System.out.println(" The new sum if a , b, c is : "+ new_sum);
        System.out.println(" The differencr between new sun and old sum is : " + diff);
    }
}

class CD extends BC{
    int d;
    CD(int a , int b , int c ,int d){
        super(a, b, c);
        this.d = d;
    }

    void display3(){
        System.out.println("The value of d is : " + d);
        System.out.println(" The sum of a , b, c and d is : "+ (new_sum + d));

    }
}

public class Inheritance_example{
    public static void main(String[] args){
        CD obj1 = new CD(1, 2 ,3 ,4);
        obj1.display1();
        obj1.display2();
        obj1.display3();
    }
}