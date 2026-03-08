class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
        super.sound(); //super keyword called the parent class
    }
}
class overridding{
    public static void main(String[] args) {
        Dog obj = new Dog(); 
        obj.sound();
    }
}
