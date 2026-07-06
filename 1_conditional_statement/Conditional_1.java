                                        // if else statement

import java.util.Scanner;

// public class Conditional_1 {
//     public static void main(String agrs []){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your age: ");
//         int age = sc.nextInt();

//         if (age >= 18) {
//             System.out.println("You are eligible to vote.");
//         } else {
//             System.out.println("You are not eligible to vote.");
//         }

//         sc.close();
//     }
// }

public class Conditional_1 {
    public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter a number: ");

    //     int num = sc.nextInt();
    //     if (num % 2 == 0) {
    //         System.out.println("The number is even.");
    //     } else {
    //         System.out.println("The number is odd.");
    //     }
    // }

    // wap to chech greater num 

        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // if(a == b) {
        //     System.out.println("Both are equal");        
        // }else {
        //     if( a> b) {
        //         System.out.println("A is greater than B");
        //     } else {
        //         System.out.println("B is greater than A");
        //     }
        // }

        // Scanner sc = new Scanner(System.in);
        // int button = sc.nextInt();

        // if(button == 1) {
        //     System.out.println("Hello");
        // } else if(button == 2) {
        //     System.out.println("namaste");
        // } else if(button == 3) {
        //     System.out.println("Bonjour");
        // } else{
        //     System.out.println("Invalid button");
        // }       // it is easy for few btn but for many btn we use Switch

        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();
        switch (button) {
            case 1:System.out.println("Hello");                
                break;
            case 2:System.out.println("namaste");                
                break;
            case 3:System.out.println("Bonjour");                
                break;
        
            default:
                
                break;
        }
        sc.close();
    }
}
   