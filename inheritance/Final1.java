// wap to make use of final variable in java 

public class Final1 {
    final int speed = 80;
    void display() {
        System.out.println("Speed Limit = " + speed);
    }
    public static void main(String[] args) {
        Final1 obj = new Final1();
        obj.display();
    }
}
 