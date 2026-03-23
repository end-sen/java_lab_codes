public class Dhanushka{
    String name;
    int age;
    String nation;
    String uni;
    String degree;
    int year;
    String company;
    String position;
    int experience;
    Dhanushka (String name, int age, String nation, String uni, String degree, int year, String company, String position, int experience){
        this.name = name;
        this.age = age;
        this.nation = nation;
        this.uni = uni;
        this.degree = degree;
        this.year = year;
        this.company = company;
        this.position = position;
        this.experience = experience;
    }
    
    static void display_personal_details(Dhanushka d){
        System.out.println("Personal Details: ");
        System.out.println("------------------------");
        System.out.println("Name: " + d.name);
        System.out.println("Age: " + d.age);
        System.out.println("Nationality: " + d.nation);
    }
    static void display_education_details(Dhanushka d){
        System.out.println("Education Details: ");
        System.out.println("------------------------");
        System.out.println("University: " + d.uni);
        System.out.println("Degree: " + d.degree);
        System.out.println("Graduation Year: " + d.year);
    }
    static void display_professional_details(Dhanushka d){
        System.out.println("Professional Details: ");
        System.out.println("------------------------");
        System.out.println("Company: " + d.company);
        System.out.println("Position: " + d.position);
        System.out.println("Experience (years): " + d.experience);
    }
    public static void main(String[] args){
        Dhanushka d = new Dhanushka("Dhanushka Silva", 28, "Sri Lankan", "University of Colombo", "B.Sc in IT", 2018, "Tech Solutions", "Software Engineer", 5);
        display_personal_details(d);
        display_education_details(d);
        display_professional_details(d);
    }
}