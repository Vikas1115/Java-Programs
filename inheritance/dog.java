public class dog {
    void display(){
        System.out.println("display");
    }
}
class animal extends dog{
    void show(){
        System.out.println("show");
    }
}

class puppy extends animal{
    void printf(){
        System.out.println("printf");

    }
    public static void main(String[] args) {
        puppy a1 = new puppy();
        a1.display();
        a1.show();
        a1.printf();
    }
    
}