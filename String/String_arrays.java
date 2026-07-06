/* 
 * ############################ use StringBuilder intead of char & String array of string in Java ############################
 * because StringBuilder provides more functionality and is mutable,
 */


package String;
import java.util.*;


// String array is an array of characters. with fixed size.

public class String_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the size of the string array:");
        // int n = sc.nextInt();
        // sc.nextLine(); // Consume the newline character left by nextInt

        // String[] strArray = new String[n];

        // System.out.println("Enter " + n + " strings:");
        // for (int i = 0; i < n; i++) {
        //     strArray[i] = sc.nextLine();
        // }

        // System.out.println("You entered:");
        // for (String str : strArray) {
        //     System.out.println(str);
        // }


        // String[] stringArray1 ;  //Declaration of the String Array without specifying the size  
        // String[] stringArray2 = new String[2];   //Declarartion by specifying the size  

        // String[] strAr1=new String[] {"Ani", "Sam", "Joe"}; //inline initialization  
        // String[] strAr2 = {"Ani", "Sam", " Joe"};  
        // String[] strAr3= new String[3]; //Initialization after declaration with specific size  
        // // strAr3[0]= "Ani";  
        // // strAr3[1]= "Sam";  
        // // strAr3[2]= "Joe";        //OR loop 

        // for (String val : strAr2) {
        //     System.out.println(val);
        //     Arrays.sort(strAr3);
        //     System.out.println("sorted array : " + Arrays.toString(strAr3));
        // }


        // // new elements can be added to the string array using the index

        // String[] sa = new String[7]; // Creating a new Array of Size 7  
        //     sa[0] = "A"; // Adding Array elements  
        //     sa[1] = "B";  
        //     sa[2] = "C";  
        //     sa[3] = "D";  
        //     sa[4] = "E";  
        //     System.out.println("Original Array Elements:" + Arrays.toString(sa));  

        //     sa[5] = "F"; // Adding new elements to the Array
        //     sa[6] = "G";
        //     System.out.println("New Array Elements:" + Arrays.toString(sa));

        //input and output of string array
        // System.out.println("Enter the size of the string array:");  

        // char str[] = new char[10];
        // str = sc.nextLine().toCharArray(); // Taking input from the user and converting it to a character array
        // //getline and delimater in String array

        //wap to reverse a character array      tc:O(n)
        // System.out.println("Enter a string to reverse:");
        // String input = sc.nextLine();
        // char[] charArray = input.toCharArray(); // Convert the string to a character array
        // int left = 0;
        // int right = charArray.length - 1;
        // while (left < right) {
        //     // Swap characters at left and right indices
        //     char temp = charArray[left];
        //     charArray[left] = charArray[right];
        //     charArray[right] = temp;
        //     left++;
        //     right--;
        // }

// so in java we cant have amny pre function in java like string or char array by stl but in java we can use StringBuilder to reverse a string        
        //wap to reverse a string array
        String str = "Hello World";
        
        // Reverse the string using StringBuilder in Java
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Reversed string: " + reversed);
        sc.close();

    }    
}
