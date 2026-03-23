class Person{
    public String name;
    private int Aadhrano;

    Person(String name,int Aadhrano){
        this.name = name;
        this.Aadhrano = Aadhrano;
    }

    public String getname(){
        return name;
    }

    public void aadhar(){
        System.out.println("The aadhar nu is: "+Aadhrano);
    }
}

class Details{
    public static void main(String[] args){
        Person p1 = new Person("Rahul" , 123456789);

        System.out.println(p1.getname());
        p1.aadhar();
        

} 