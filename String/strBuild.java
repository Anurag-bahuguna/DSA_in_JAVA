package String;
import java.util.*;

public class strBuild {
    public static void main(String[] args) {
        // String str = "h";
        // System.out.println(str);
        // System.out.println(str + "e");
        // System.out.println(str + "l");
        // System.out.println(str + "l");
        // System.out.println(str + "o");           
                 // but it took more time and space
                // StringBuilder is used to create a mutable string

        // StringBuilder sb = new StringBuilder("anurag");
        // System.out.println(sb);

        // //char at index 0
        // System.out.println(sb.charAt(0));

        // //set char at index 0
        // sb.setCharAt(0, 'A');
        // System.out.println(sb);
        
        // //insert char at index 0
        // sb.insert(0, "D" );

        // // delete char at index 0
        // sb.delete(0, 1);
        // System.out.println(sb);

        // // append string
        // sb.append("bahuguna");
        // System.out.println(sb);
        

        // //1. reverse string
        // StringBuilder sb = new StringBuilder("hello");

        // for (int i=0; i < sb.length() / 2; i++) {
        //     int front = i;
        //     int back = sb.length() - 1 - i;

        //     // swap
        //     char frontChar = sb.charAt(front);
        //     char backChar = sb.charAt(back);

        //     sb.setCharAt(front, backChar);
        //     sb.setCharAt(back, frontChar);
        // }
        // System.out.println(sb); // Output: "olleh"

        //2. reverse string using built-in method
        StringBuilder sb = new StringBuilder("hello");
        sb.reverse();
        System.out.println(sb); // Output: "olleh"

        // swap 
        StringBuilder sb1 = new StringBuilder("hello");
        StringBuilder sb2 = new StringBuilder("world"); 
        System.out.println("Before swap: sb1 = " + sb1 + ", sb2 = " + sb2);
        
    

    }    
}
