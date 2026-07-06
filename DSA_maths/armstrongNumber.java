//armstrong number
package DSA_maths;

public class armstrongNumber {
    public static boolean isArmstrong(int n) {
        int originalNumber = n;
        int sumOfCubes = 0;
    //1. way
        // int digits = String.valueOf(n).length(); // count the number of digits
        // while (n != 0) {
        //     int digit = n % 10;
        //     sumOfCubes += Math.pow(digit, digits);
        //     n /= 10;
        // }
    //2. way
        while (n != 0) {
            int digit = n % 10; // get the last digit
            sumOfCubes += digit * digit * digit; // cube the digit and add to sum
            n /= 10; // remove the last digit
            
        }
        return sumOfCubes == originalNumber; // check if the sum of powers equals the original number
    }
    public static void main(String[] args) {
        int n = 153; // true but for 111 it will return false

        if (isArmstrong(n)) {
            System.out.println(n + " is an Armstrong number");
        } else {
            System.out.println(n + " is not an Armstrong number");
        }
    } 
    
}