
import java.util.Scanner;

public class func_1 {
    // wap to print user name
    // public static void printMyName(){
    //     System.out.println("my name is anurag");
    //     return ; 
    // }
    
    // public static void main(String[] args) {
    //     printMyName();
    // }   

    // public static void printMyName(String name){
    //     System.out.println("my name is " + name);
    //     return ; 
    // }
    
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter your name: ");
    //     String name = sc.nextLine();
    //     printMyName(name);
    //     sc.close();
    // }

    // make a function to add two numbers and return the result
    // public static int add(int a, int b){
    //     int result = a+b;
    //     return result;  // it return the to the main function 
    // }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter values of a and b: ");

    //     int a = sc.nextInt();
    //     int b = sc.nextInt();

    //     int result = add(a, b);
    //     System.out.println("addition of " +a + " and " + b + " is: " + result);
    //     sc.close();

    public static void factorial(int n){
        int fact = 1;
        if (n < 0) {
            System.out.println(" Factorial is not defined for negative numbers.");
            return ;
        }else {
            for (int i = 1; i <= n; i++) {
                fact *= i;
            }
            System.out.println("Factorial of " + n + " is: " + fact);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find its factorial: ");
        int n = sc.nextInt();
        factorial(n);
        sc.close();
    }
}

    



//find product of two numbers
// find the factorial of a number