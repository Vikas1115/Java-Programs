// wap to make use of abstract class in java

abstract class Animal {
    abstract void sound();
    void sleep() {
        System.out.println("Animals sleep...");
    }
}
class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks!");
    }
}
public class absta {
    public static void main(String[] args) {
        Animal a = new Dog();   
        a.sound();             
        a.sleep();
    }
}


