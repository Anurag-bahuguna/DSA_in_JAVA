package String;
import java.util.Scanner;

public class EX_4 {
    public static void main(String[] args) {
        //Take an array of Strings input from the user & find the cumulative (combined) length of all those strings.
        // Scanner sc = new Scanner(System.in);
        // System.out.println( "Enter the number of strings you want to input:");
        // int size = sc.nextInt();

        // String array[] = new String[size];

        // int totallength = 0;
        // System.out.println("Enter the strings:");
        // for (int i = 0; i < size; i++) {
        //     array[i] = sc.nextLine();
        //     totallength += array[i].length();
        // }

        // System.out.println("The cumulative length of all the strings is: " + totallength);

//         Input a string from the user. Create a new string called ‘result’ in which you will replace the letter ‘e’ in the original string with letter ‘i’. 
        // Example : 
        // original = “eabcdef’ ; result = “iabcdif”
        // Original = “xyz” ; result = “xyz”

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string: ");
        String original = sc.nextLine();

        // String result = original.replace('e', 'i');

                    //OR

        String result = "";
        for (int i = 0; i < original.length(); i++) {
            if (original.charAt(i) == 'e') {
                result += 'i';
            } else {
                result += original.charAt(i);
            }
        }

        System.out.println("Original String: " + original);
        System.out.println("Result String: " + result);


        //Input an email from the user. You have to create a username from the email by deleting the part that comes after ‘@’. Display that username to the user.
        // Example : 
        // email = “apnaCollegeJava@gmail.com” ; username = “apnaCollegeJava” 
        // email = “helloWorld123@gmail.com”; username = “helloWorld123”

    }
}


// https://docs.google.com/document/d/1Q3rPJ82ep4LYxrqjl8mEjbHCEQAQPUSuJq0bo8hAQ0w/edit?tab=t.0
