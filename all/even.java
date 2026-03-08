// WAP TO JAVA CHECK THE EVEN OR ODD NUMBER
import java.util.Scanner;
class even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number ");
        int n = sc.nextInt();
        if (n%2==0) {
            System.out.println("even number");
        }
       else{
        System.out.println("odd number");
       }
    }
}
