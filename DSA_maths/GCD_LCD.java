package DSA_maths;
import java.util.Scanner;

public class GCD_LCD {
    //GCD of two numbers 
    public static int GCD(int a,int b) {
        while (a > 0 && b > 0) {
            if (a > b) {
                a = a % b;
            } else {
                b = b % a;
            }
        }
        return a == 0 ? b : a; // return the non-zero value
    }
    //LCM of two numbers
    public static int LCM(int a,int b) {
        int GCD = GCD(a, b);    //calls the static method, passing a and b as arguments.
        return (a * b) / GCD; // LCM = (a * b) / GCD
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = GCD(a,b);
        System.out.println("GCD is: " + result);
        int result2 = LCM(a,b);
        System.out.println("LCM is: " + result2);
        sc.close();
    }    

}
