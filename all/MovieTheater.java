// wap to java  a movie therater has the following ticket prize rule 
// 1 chidren under 12 yeras would pay 5$
// 2 seniors 65 years and older would pay 7$
// 3 regular adult 12 -64 yrs would pay 10$
// 4 members get 2 dollar discount on all ticket price 
// promt user to input three age and members card if they ,determine the ticket prize

import java.util.Scanner;

public class MovieTheater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Person 1
        System.out.print("Enter age of person 1: ");
        int age1 = sc.nextInt();
        System.out.print("Do you have membership card? (yes/no): ");
        String member1 = sc.next();
        int price1;

        if (age1 < 12) {
            price1 = 5;
        } else if (age1 >= 65) {
            price1 = 7;
        } else {
            price1 = 10;
        }
        if (member1.equalsIgnoreCase("yes")) {
            price1 = price1 - 2;
        }
        System.out.println("Ticket price for person 1 = $" + price1);

        // Person 2
        System.out.print("Enter age of person 2: ");
        int age2 = sc.nextInt();
        System.out.print("Do you have membership card? (yes/no): ");
        String member2 = sc.next();
        int price2;

        if (age2 < 12) {
            price2 = 5;
        } else if (age2 >= 65) {
            price2 = 7;
        } else {
            price2 = 10;
        }
        if (member2.equalsIgnoreCase("yes")) {
            price2 = price2 - 2;
        }
        System.out.println("Ticket price for person 2 = $" + price2);

        // Person 3
        System.out.print("Enter age of person 3: ");
        int age3 = sc.nextInt();
        System.out.print("Do you have membership card? (yes/no): ");
        String member3 = sc.next();
        int price3;

        if (age3 < 12) {
            price3 = 5;
        } else if (age3 >= 65) {
            price3 = 7;
        } else {
            price3 = 10;
        }
        if (member3.equalsIgnoreCase("yes")) {
            price3 = price3 - 2;
        }
        System.out.println("Ticket price for person 3 = $" + price3);

        sc.close();
    }
}
