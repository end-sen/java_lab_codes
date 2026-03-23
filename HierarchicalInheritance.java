class Parent {
    int sum1;
    int sum2;
    int diff;

    Parent(int a, int b, int c, int d) {
        this.sum1 = a + b;
        this.sum2 = c + d;
        this.diff = sum1 - sum2;
    }

    void display3() {
        System.out.println("The sum of a and b is : " + sum1);
        System.out.println("The sum of c and d is : " + sum2);
        System.out.println("The difference is : " + diff);
    }
} // 🔹 Parent class ends here

// 🔹 Child 1
class Child1 extends Parent {
    int a, b;

    Child1(int a, int b, int c, int d) {
        super(a, b, c, d);  // calling Parent constructor
        this.a = a;
        this.b = b;
    }

    void display1() {
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
    }
}

// 🔹 Child 2
class Child2 extends Parent {
    int c, d;

    Child2(int a, int b, int c, int d) {
        super(a, b, c, d);  // calling Parent constructor
        this.c = c;
        this.d = d;
    }

    void display2() {
        System.out.println("Value of c: " + c);
        System.out.println("Value of d: " + d);
    }
}

// 🔹 Main Class
public class HierarchicalInheritance {
    public static void main(String[] args) {

        Child1 obj1 = new Child1(1, 2, 3, 4);
        obj1.display1();
        obj1.display3();

        System.out.println();

        Child2 obj2 = new Child2(1, 2, 3, 4);
        obj2.display2();
        obj2.display3();
    }
}
