// class and objects and constructors and polymorphism
class Pen{
    // properties 
    String color;
    String type;
    //methods : basically functions inside class.
    public void write() {
        System.out.println("write something");
    }
    public void printcolor(){
        System.out.println(this.color);
    }
    public void printtype(){
        System.out.println(this.type);
    }
}
public class OOPS {
    public static void main(String args[]){
        // Student s3 = new Student();
        // s3.name = "raghu";
        // s3.age = 19;
        // pen1.write();

    
        // Pen pen2 = new Pen();
        // pen2.color = "red";
        // pen2.type = "ballpen";
        // pen2.printcolor();
        // s3.printinfo();
        // pen2.printtype();
        // s3.printinfo();
        // parametarized CONSTRUCTOR
        Student s1 = new Student("raghu",20);
        s1.printinfo(); 
        // COPY CONSTRUCTOR
        Student s2 = new Student(s1);
        s2.printinfo();
        // non paramaterized constructor 
        Student s3 = new Student();
        s3.name ="raghunath";
        s3.age = 21;
        s3.printinfo();
        s3.print("raghu");
        s3.print(23);
        s3.print("raghu",23);
    }
}
class Student {
    String name;
    int age;
    public void printinfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    // parametarized CONSTRUCTOR
    Student(String name,
    int age){
        this.name = name;
        this.age = age;
    }
    // COPY CONSTRUCTOR
    Student(Student s){
        this.name = s.name;
        this.age = s.age;
    }
    // non paramaterized constructor 
    Student(){

    }
    public void print(String name){
        System.out.println(name);
    }
    public void print(int age){
        System.out.println(age);
    }
    public void print(String name,int age){
        System.out.println(name +" "+ age);
    }
}

