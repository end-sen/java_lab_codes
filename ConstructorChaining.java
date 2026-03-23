class Grandparent{
    Grandparent(){
        System.out.println("Grandparent Constructor");
    }

    void display(){
        System.out.println("Grandparent Display Method");
    }
}

class Parent extends Grandparent{
    Parent(){
        System.out.println("Parent Constructor");
    }

    void display(){
        System.out.println("Parent Display Method");
    }
}

class child extends Parent{
    child(){
        System.out.println("Child Constructor");
    }

    void display(){
        System.out.println("Child Display Method");
    }
}
public class ConstructorChaining {
    public static void main(String[] args) {
        child c = new child();
        c.display();
    }
}

