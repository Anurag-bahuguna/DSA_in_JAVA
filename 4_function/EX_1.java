import java.util.Scanner;

public class EX_1 {
    // Enter 3 num from user and make a function to print their avg
    // public static void avg(int a, int b , int c){
    //     double average = (a + b + c) / 3.0;
    //     System.out.println("The average of " + a + ", " + b + ", and " + c + " is: " + average);
    // }

    // public static void main(String[] args) {
    //    Scanner sc = new Scanner(System.in);
    //    System.out.println("enter the 3 numbers"); 

    //    int a = sc.nextInt();
    //    int b = sc.nextInt();
    //    int c = sc.nextInt();
       
    //    avg(a, b, c);
    //    sc.close();
    // }

    //write a fuction to print the sum of all odd numbers from 1 to N
    // public static void sumOddNumbers(int n){
    //     int sum = 0;
    //     for (int i = 1; i <= n; i++) {
    //         if (i % 2 != 0) {
    //             sum += i;                
    //         }
    //     }
    //     System.out.println("The sum of all odd numbers from 1 to " + n + " is: " + sum);
    // }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter a number N to find the sum of all odd numbers from 1 to N: ");
    //     int n = sc.nextInt();
    //     sumOddNumbers(n);

    //     sc.close();
    // }

    //waf which takes in 2 numbers and returns the greater of those two.
    // public static void greaterNUmber(int a , int b){
    //     if(a > b) {
    //         System.out.println("The greater number is a : " + a);
    //     } else if (b > a) {
    //         System.out.println("The greater number is b: " + b);
    //     } else {
    //         System.out.println("Both numbers are equal.");
    //     }
    // }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter the 2 numbers");

    //     int a = sc.nextInt();
    //     int b = sc.nextInt();

    //     greaterNUmber(a,b);
    //     sc.close();
    // }
    //waf that takes redius of circle and returns the area of that circle.

    //waf takes in age as input and returns whether the person is eligible to vote or not.
    public static void votingMachine(int age){
        if (age >=18) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter your age to check if you are eligible to vote: ");
        int age = sc.nextInt();

        votingMachine(age);


        sc.close();
    }

    //write an infinite loop using do while condition

    //WAP to enter the num till the user wants and at the end it should display the count of positive , negative and zero numbers entered by the user.

    //


}
