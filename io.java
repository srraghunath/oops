public class io{ 
    public static void main(String args[]){
        
    }
}
class Shape(){
    public void area(){
        System.out.println("displays area");
    }
}
class Triangle extends Shape { 
    public void area(int l,int h){
        System.out.println(1/2*l*h);
    }
}
class Equilateralt extends Triangle {
    public void area(int l,int h){
        System.out.println(1/2*l*h);
    }
}
class circle extends Shape {
    public void area(int r){
        System.out.println(2*3.14*r*r);
    }
}
