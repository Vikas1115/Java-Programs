// you need to manage the list of student names with arr the program will allow user to input a index to retrive corponding name if index is out of bouns the program will handle the exception greasefully

import java.util.*;

public class StudentList {
    public static void main(String[] args) {
        String[] students = {"Rohan", "Priya", "Aman", "Sita", "Vikas"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter index to get student name: ");
        try {
            int index = sc.nextInt();
            System.out.println("Student at index " + index + " is: " + students[index]);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Index is out of bounds! Please enter a valid index (0 to " 
                                + (students.length - 1) + ").");
        }
        catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }
}
