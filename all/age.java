// WAP TO JAVA PROGRAM CHECK THE CITIZEN 
import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();  
        System.out.print("Enter your citizenship: ");
        String citizen = sc.nextLine();
        if (age >= 18 && citizen.equalsIgnoreCase("Indian")) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are NOT eligible to vote.");
        }
    }
}
