// login system

import java.util.Scanner;

public class PasswordLoginLoop {
    public static void main(String[] args) {
        int attempts=3;
        Scanner sc = new Scanner(System.in);
        int correctPassword = 4444;
        while (attempts >0) {
            System.out.print("Enter Password: ");
            int password = sc.nextInt();
            if (password==correctPassword) {
                System.out.println("Login Successful!");
                return; 
            } else {
                attempts--;
                System.out.println("Incorrect Password! Attempts left: " + attempts);
            }
        }
        System.out.println("Too many failed attempts. Access Denied!");
    }
}


