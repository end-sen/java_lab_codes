class Shape{
    static void diplay(int a){
        System.out.println("Area of square: " + (a*a));
    }
    static void diplay(int l, int b){
        System.out.println("Area of rectangle: " + (l*b));
    }
    static void display(double r){
        System.out.println("Area of circle: " + (3.14*r*r));
    }

    public static void main(String[] args){
        diplay(5);
        diplay(4,6);
        display(7.5);
    }
}