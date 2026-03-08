// wap in java to calculate the factorial of a integer using for loop import java.util.Scanner;
import java.util.Scanner;
public class FactorialForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long fact = 1; 
        for (int i = 1; i <= n; i++) {
            fact = fact * i;   
        }
        System.out.println("Factorial of  is: " + fact);
    }
}
