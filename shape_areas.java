abstract class Shape{
    abstract void area();
}

class Rectangle extends Shape{
    int l = 10 , b = 5;

    void area(){
        System.out.println("Area of Rectangle: " + (l*b));
    }
}

class Circle extends Shape{
    int r = 7;
    final double pi = 3.14;

    void area(){
        System.out.println("Area of Circle: " + (pi*r*r));
    }
}

class Triangle extends Shape{
    int h = 8 , ba = 6;

    void area(){
        System.out.println("Area of Triangle: " + (0.5*h*ba));
    }
}

class shape_areas{
    public static void main(String[] args){
        Shape s;
        s = new Rectangle();
        s.area();

        
    }
}