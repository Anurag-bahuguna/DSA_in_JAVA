package String;

public class reversingWord {
    // Function to reverse the words in a given string
    public String reverseWords(String s) {
        int n= s.length();
        int st = 0; int end = n-1;
        
        while(st < end) {           //reverse
            String temp = s[st];
            s[st] = s[end];
            s[end] = temp;

            st++;
            end--;
        }

        for (int i=0; i<n; i++) {
            String word =" ";
            while (int i<n && s[i]!=' ') {
                word += s[i];
                i++;
            }
            while(st < end) {           //reversing indiv
                String temp = word[st];
                word[st] = word[end];
                word[end] = temp;

                st++;
                end--;
            } 
            if (word.length() > 0){
                int ans += " " + word;
            }
        }
        return ans.subString(1);
    }
                

    public static void main(String[] args) {
        String s= "the sky is blue";
        String result = reversingWord(s);

    }
}


/*
 * package String;

public class reversingWord {
    // Function to reverse the words in a given string
    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+"); // Split by spaces
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i != 0) sb.append(" ");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String s = "the sky is blue";
        String result = reverseWords(s);
        System.out.println(result); // Output: blue is sky the
    }
}
 */