interface A{
    default void display(){
        System.out.println("This is interface A");
    }
}

interface B{
    default void display(){
        System.out.println("This is interface B");
    }
}

class C implements A, B{
    public void display(){
        A.super.display();
        B.super.display();
    }
}

class multipleInheritance{
    public static void main(String[] args){
        C obj = new C();
        obj.display();
    }
}