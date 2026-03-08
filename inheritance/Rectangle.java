public class Rectangle {

    int length;
    int breadth;
    Rectangle(int length, int breadth) {
        this.length = length;  
        this.breadth = breadth;
        System.out.println("Area = " + (length * breadth));
    }    public static void main(String[] args) {
        Rectangle rt = new Rectangle(4, 11);
    }
}
