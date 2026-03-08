// import java.util.*;
// public class firstclass {
    // public static void main(String[] args){
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter your age: ");
    //     int age = sc.nextInt();
    //     if(age>=18){
    //         System.out.print("adult");
    //     }
    //     else{
    //         System.out.print("not adult");
    //     }

    // }

    // public static void main(String[] args){
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter your number: ");
    //     int num = sc.nextInt();
    //     if(num%2==0){
    //         System.out.print("even");
    //     }
    //     else{
    //         System.out.print("odd");
    //     }

    // }


//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter your num: ");
//         int a = sc.nextInt();
//         System.out.print("Enter your num: ");
//         int b = sc.nextInt();
//         if(a==b){
//             System.out.print("a equal is b");
//         }
//         else{
//             if(a>b){
//             System.out.print("a gretarthan b");
//             }
//             else{
//                 System.out.println("a lessthan b");
//             }
//         }

//     }
// }
// public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter your button: ");
//         int button = sc.nextInt();
//         switch (button) {
//             case 1: System.out.println("Hello");
                
//                 break;
//             case 2: System.out.println("Nameste");
                
//                 break;
//             case 3: System.out.println("Banjour");
                
//                 break;
        
//             default: System.out.println("invaild button");
//         }
// }
// }

// public static void main(String[] args){
    // Scanner sc = new Scanner(System.in);
    // System.out.print("Enter your number: ");
    // int n = sc.nextInt();
    // for(int i=1;i<=10;i++){
    //     System.out.println(n*i);
        
    // }
    
//     int i=0;
//     do{
//         System.out.println("HEllO WORLD!");
//         i++;
//     }while (i<=10)  ;
// }

// int n=4;
// int m=5;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=m;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }
// }
// }



// import java.util.*;
// public class firstclass {
//     public static int calculatesum(int a, int b){
//         System.out.println(a +b);
//         return 0;
//     }
//     public static void main(String[] args) {
//         Scanner vikas = new Scanner(System.in);
//         System.out.println("enter the number:");
//         int a = vikas.nextInt();
//         System.out.println("enter the number:");
//         int b = vikas.nextInt();

//         calculatesum(a,b);
//     }
// }

// import java.util.*;
// public class firstclass {
//     public static int productmulti(int a, int b){
//         System.out.println(a*b);
//         return 0;
//     }
//     public static void main(String[] args) {
//         Scanner vikas = new Scanner(System.in);
//         System.out.println("enter the number:");
//         int a = vikas.nextInt();
//         System.out.println("enter the number:");
//         int b = vikas.nextInt();

//         productmulti(a,b);
//     }
// }



// import java.util.*;
// public class firstclass {
//     public static int Printfactorial(int n){
//         if(n<0){
//             System.out.println("invaild number");
//             return 0;
//         }
//         int factorial=1;
//         for(int i=n;i>=1;i--){
//             factorial=factorial*i;
//         }
//         System.out.println(factorial);
//         return 0;
//     }
//     public static void main(String[] args) {
//         Scanner vikas = new Scanner(System.in);
//         System.out.println("enter the number:");
//         int n = vikas.nextInt();

//         Printfactorial(n);
//     }
// }


// import java.util.*;
// public class firstclass {
//     public static void main(String args[]){
//         Scanner sc= new Scanner(System.in);
//         System.out.println("enter the number");
//         int vikas = sc.nextInt();
//         int number[]= new int[vikas];
//         // input
//         for(int i=0;i<vikas;i++){
//             number[i]=sc.nextInt();
//         }
//         int x =sc.nextInt();
//         // output
//         for(int i=0;i<number.length;i++){
//             if(number[i]==x){
//             System.out.println("x at found in index:" +i);
//             }
//         }
// }
// }


// import java.util.*;
// public class firstclass {
//     public static void main(String args[]){
//         Scanner sc= new Scanner(System.in);
//         int row = sc.nextInt();
//         int cal = sc.nextInt();
//         int number[][]= new int[row][cal];
//         // input
//         for(int i=0;i<row;i++){
//            for(int j=0;j<cal;j++){
//             number[i][j]=sc.nextInt();
//            }
//         }
        
//     for(int i=0;i<row;i++){
//            for(int j=0;j<cal;j++){
//            System.out.println(" ");
//            }
//            System.out.println();
//         }
        
// }
// }


import java.util.*;
public class firstclass {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the name:-");
        String name = sc.nextLine();
        System.out.println("your name is: " +name);
    }
}
