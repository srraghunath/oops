public class abstraction { 
    public static void main(String args[]){
        horse h1 = new horse();
        h1.eat();
    }
}
interface Animal {
    public void eat();
}
class horse implements Animal {
    horse(){
        System.out.println("horse..");
    }
    public void eat() {
        System.out.println("raghuuuuu..");
    }
}
