package functions;
// a program difine student class with attributes like student id name age and marks of three subjects display student details including percentage of marks

import java.util.Scanner;
class Student {
    int studentId;
    String name;
    int age;
    float marks1, marks2, marks3;
    void inputDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        studentId = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Age: ");
        age = sc.nextInt();
        System.out.print("Enter Marks in Subject 1: ");
        marks1 = sc.nextFloat();
        System.out.print("Enter Marks in Subject 2: ");
        marks2 = sc.nextFloat();
        System.out.print("Enter Marks in Subject 3: ");
        marks3 = sc.nextFloat();
    }
    float calculatePercentage() {
        return (marks1 + marks2 + marks3) / 3;
    }
    void displayDetails() {
        System.out.println("\n----- Student Details -----");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks in Subject 1: " + marks1);
        System.out.println("Marks in Subject 2: " + marks2);
        System.out.println("Marks in Subject 3: " + marks3);
        System.out.println("Percentage: " + calculatePercentage() + "%");
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        Student s1 = new Student(); 
        s1.inputDetails();
        s1.displayDetails();
    }
}
