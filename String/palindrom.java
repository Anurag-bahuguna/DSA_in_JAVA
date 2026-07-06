package String;

public class palindrom {
    // class Solution {
    // public boolean isAlphaNum(char ch) {
    // if ((ch >= '0' && ch <= '9') || (Character.toLowerCase(ch) >= 'a' &&
    // Character.toLowerCase(ch) <= 'z')) {
    // return true;
    // }
    // return false;
    // }

    // public boolean isPalindrome(String s) {
    // int st =0 ;
    // int end = s.length() - 1;

    // while (st < end) {
    // char charSt = s.charAt(st);
    // char charEnd = s.charAt(end);

    // if(!isAlphaNum(charSt)) {
    // st ++;
    // continue;
    // }
    // if(!isAlphaNum(charEnd)) {
    // end --;
    // continue;
    // }
    // if(Character.toLowerCase(charSt) != Character.toLowerCase(charEnd)) {
    // return false;
    // }
    // st ++; end --;
    // }
    // return true;
    // }
    // }

    // OR by java function that check wheather a character is alphanumeric or not?
    class Solution {
        // You can remove your custom isAlphaNum method entirely,
        // or keep it and modify it to use Character.isLetterOrDigit() for consistency.
        // For example:
        public boolean isAlphaNum(char ch) {
            return Character.isLetterOrDigit(ch);
        }

        public boolean isPalindrome(String s) {
            int st = 0;
            int end = s.length() - 1;

            while (st < end) {
                char charSt = s.charAt(st);
                char charEnd = s.charAt(end);

                // Use Character.isLetterOrDigit() directly
                if (!Character.isLetterOrDigit(charSt)) {
                    st++;
                    continue;
                }
                // Use Character.isLetterOrDigit() directly
                if (!Character.isLetterOrDigit(charEnd)) {
                    end--;
                    continue;
                }

                // Your existing logic for comparison
                if (Character.toLowerCase(charSt) != Character.toLowerCase(charEnd)) {
                    return false;
                }
                st++;
                end--;
            }
            return true;
        }
    }

    // OR
    // public boolean isPalindrome(String s) {
    // StringBuilder sb = new StringBuilder();
    // for (char ch : s.toCharArray()) {
    // if (Character.isLetterOrDigit(ch)) {
    // sb.append(Character.toLowerCase(ch));
    // }
    // }
    // String cleaned = sb.toString();
    // int left = 0, right = cleaned.length() - 1;
    // while (left < right) {
    // if (cleaned.charAt(left) != cleaned.charAt(right)) {
    // return false;
    // }
    // left++;
    // right--;
    // }
    // return true;
    // }
}

/* ############ remove of occurreanse ####### */
/* in c++ we can use string and strarray for this and above program */
/*
 * For string manipulation (like your original removeOccurrences problem),
 * StringBuilder is the correct tool to achieve mutable operations like delete()
 * (equivalent to erase()) and indexOf() (equivalent to find()).
 * 
 * For managing collections of items (including strings or characters),
 * ArrayList provides remove() and indexOf() methods that serve similar
 * conceptual purposes for list manipulation.
 */


//  import java.lang.StringBuilder; // Not strictly needed, as java.lang is auto-imported

// public class StringBuilderExample {
//     public static void main(String[] args) {
//         StringBuilder sb = new StringBuilder("This is a test string.");
//         String partToRemove = "test";

//         System.out.println("Original StringBuilder: " + sb);

//         // find() equivalent
//         int index = sb.indexOf(partToRemove);
//         System.out.println("Index of '" + partToRemove + "': " + index); // Output: 10

//         if (index != -1) {
//             // erase() equivalent
//             sb.delete(index, index + partToRemove.length());
//         }

//         System.out.println("Modified StringBuilder: " + sb); // Output: This is a  string.

//         // You can also use methods like replace (which is an overloaded delete+insert essentially)
//         sb.replace(0, 4, "That"); // Replaces "This" with "That"
//         System.out.println("After replace: " + sb); // Output: That is a  string.
//     }
// }

// import java.util.ArrayList;

// public class ArrayListExample {
//     public static void main(String[] args) {
//         ArrayList<String> words = new ArrayList<>();
//         words.add("apple");
//         words.add("banana");
//         words.add("cherry");
//         words.add("date");
//         words.add("banana");

//         System.out.println("Original ArrayList: " + words);

//         String targetWord = "banana";

//         // find() equivalent (for the word itself)
//         int indexOfBanana = words.indexOf(targetWord);
//         System.out.println("Index of first '" + targetWord + "': " + indexOfBanana); // Output: 1

//         // erase() equivalent (remove by index)
//         if (indexOfBanana != -1) {
//             words.remove(indexOfBanana);
//         }
//         System.out.println("After removing first 'banana' by index: " + words); // Output: [apple, cherry, date, banana]

//         // Another erase() equivalent (remove by object)
//         words.remove("cherry");
//         System.out.println("After removing 'cherry' by object: " + words); // Output: [apple, date, banana]

//         // If you had an ArrayList<Character>
//         ArrayList<Character> chars = new ArrayList<>();
//         chars.add('a');
//         chars.add('b');
//         chars.add('c');
//         System.out.println("Original Character ArrayList: " + chars);
//         int indexOfC = chars.indexOf('c');
//         System.out.println("Index of 'c': " + indexOfC); // Output: 2
//         if (indexOfC != -1) {
//             chars.remove(indexOfC);
//         }
//         System.out.println("After removing 'c': " + chars); // Output: [a, b]
//     }
// }