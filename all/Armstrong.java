// write a program  to check a number is amstrong or not
import java.util.Scanner;
class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = num, sum = 0;
        int digits = String.valueOf(num).length(); 
        while (temp > 0) {
            int r = temp % 10;           
            sum += Math.pow(r, digits);  
            temp /= 10;                  
        }
        if (sum == num)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
        sc.close();
    }
}
