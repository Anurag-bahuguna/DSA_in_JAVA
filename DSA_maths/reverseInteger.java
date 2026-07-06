package DSA_maths;

public class reverseInteger {
    // reverse integer

    public static void reverseInteger(int x) {
        int revNum = 0;
        while (x != 0) {        // this condition checks if x is not equal to 0 
            // System.out.println("Current x: " + x);
            int digit = x % 10; // get the last digit
            if (revNum > Integer.MAX_VALUE / 10 || revNum < Integer.MIN_VALUE /10) {    // check for overflow and bounderies
                System.out.println("Overflow occurred, cannot reverse the integer.");
                return; // handle overflow
            }
            revNum = revNum * 10 + digit; // logic
            x /= 10; // remove the last digit from x
        }
        System.out.println("Reversed integer: " + revNum);
    }

    public static void main(String[] args) {
        int x = 4537;
        reverseInteger(x);

        
    }
}
