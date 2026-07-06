package Array;
import java.util.Scanner;

public class Array_exp1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int choice ;
        do {
            System.out.println("Choose an option:");
            System.out.println("1. Find largest and smallest number in an array");
            System.out.println("2. Check if an array is sorted in ascending order");
            System.out.println("3. Take names as input");
            System.out.println("0. Exit");
            choice = sc.nextInt();
            sc.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    int[] number = new int[size];
                    for (int i = 0; i < size; i++) {
                        System.out.print("Enter the number " + (i + 1) + ": ");
                        number[i] = sc.nextInt();
                    }
                    findLargestSmallest(size, sc);
                    break;
                case 2:
                    takeNamesInput(size, sc);
                    break;
                // case 3:
                //     checkSortedArray(size, sc);
                //     break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 0);
        sc.close();
    }


    //Finding largest / smallest in Array
    public static void findLargestSmallest(int size, Scanner sc) {
        int number[] = new int[size];        //input
        for (int i =0; i < size; i++) {
            System.out.print("enter the number " + (i + 1) + ": ");
            number[i]= sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i =0; i < number.length; i++) {
            if (number[i] > max) {
                max = number[i];                
            }
            if (number[i] < min) {
                min = number[i];
            }
        }

        System.out.println("larger number is: " + max);
        System.out.println("smaller number is: " + min);
    }

    //Take an array of names as input from the user and print them on the screen
    public static void takeNamesInput(int size, Scanner sc) {
        String names[] = new String[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            // sc.nextLine(); // Consume the newline character
            names[i] = sc.nextLine();
        }

        //printing the names
        System.out.println("The names are: ");
        for (int i = 0; i < names.length; i++) {
            System.out.println("Name " + (i + 1) + ": " + names[i]);
        }

        sc.close();
    }
}
