package DSA_maths;
import java.util.Scanner;

public class prime {
    public static String isPrime(int n) {
        if (n <= 1) return "non-prime";
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return "non-prime";
        }
        return n + " is a prime number";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println(isPrime(n));
        sc.close();
    }

}
