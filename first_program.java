// class first_program {
//     public static void main(String[] args) {
//         System.out.println("hello world");
//         System.out.print("i am anurag\n");  
        
//         System.out.println("java is a programming language \n it is used to create applications");
//     }
// }

// print the pattern 
// class first_program {
//     public static void main(String[] args) {
//         System.out.println("    *    ");
//         System.out.println("   ***   ");
//         System.out.println("  *****  ");
//     }
// }

                        // Variables and Data Types
// public class first_program {

//     public static void main(String[] args) {
//         int a = 10; // integer data type
//         float b = 20.5f; // float data type
//         char c = 'A'; // character data type
//         String d = "Hello"; // string data type
//         boolean e = true; // boolean data type

//         System.out.println("Integer: " + a);
//         System.out.println("Float: " + b);
//         System.out.println("Character: " + c);
//         System.out.println("String: " + d);
//         System.out.println("Boolean: " + e);
//     }
// }

// wap to sum of two numbers
// public class first_program {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 20;
//         int sum = a + b;
//         System.out.println("The sum of " + a + " and " + b + " is: " + sum);

//         System.out.println("difference of " + a + " and " + b + " is: " + (a - b));
//         System.out.println("product of " + a + " and " + b + " is: " + (a * b));
//     }
// }

// wap to swap two numbers
// public class first_program {

//     public static void main(String[] args) {
//         int a = 5;
//         int b = 10;
//         int z= 0;
        
//         z =a ;
//         a = b;
//         b = z;
        
//         System.out.println("After swapping: a = " + a + ", b = " + b);
//     }
// }

// WAP to calculate the a*b/a-b  ,  a = 10, b = 5 , ans 10

// public class first_program {

//     public static void main(String[] args) {
//         int a = 10;
//         int b = 5;
//         int result = (a * b) / (a - b);
//         int z = a*b / a-b ;
//         System.out.println("The result of (a * b) / (a - b) is: " + result);
//         System.out.println("The result of a*b/a-b is: " + z);
//     }
// }


                                // INPUT in java

import java.util.Scanner;

// public class first_program {

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String name = sc.nextLine(); // Read a line of input        // next is take single word input
//         int age = sc.nextInt(); // Read an integer input
//         float height = sc.nextFloat(); // Read a float input

//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//         System.out.println("Height: " + height);
//     }
// }


// WAP to take two numbers as input and print their sum
public class first_program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first number: ");
        int a = sc.nextInt(); // Read first integer input
        
        System.out.print("Enter second number: ");
        int b = sc.nextInt(); // Read second integer input
        
        int sum = a + b; // Calculate the sum
        
        System.out.println("The sum of " + a + " and " + b + " is: " + sum); // Print the result
        
        sc.close(); // Close the scanner to avoid resource leaks
    }
}