// WAP TO JAVA CHECK THE DIVISIBLE BY 7 (100 TO 200) NUMBER
import java.util.Scanner;

class number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);     
        System.out.print("Enter a number (100 to 200): ");
        int n = sc.nextInt();
        if (n >= 100 && n <= 200) {
            if (n % 7 == 0) {
                System.out.println("Divisible by 7");
            } else {
                System.out.println("Not divisible by 7");
            }
        } else {
            System.out.println("Please enter a number between 100 and 200 only.");
        }
    }
}
