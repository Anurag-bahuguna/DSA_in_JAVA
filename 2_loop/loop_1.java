                    // Nasted loop ( loops inside loop)
import java.util.Scanner;

public class loop_1 {

    public static void squarePattern(int type) {        
        // Square pattern :
        for (int i=1; i <= 5; i++) {
            for (int j=1; j<=5; j++) {
                if (type == 1) System.out.print(" * ");
                else if (type == 2) System.out.print(" " + j + " ");
                else if (type == 3) System.out.print(" " + (char)('A' + j - 1) + " ");
            }
            System.out.println();
        }
    }

    // public static void 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);         
        System.out.println("Which pattern shape do you want?\\n" + "1. Square" + "2. ");
        int shape = sc.nextInt();

        System.out.println("Which type of pattern? \n" + "1. Star\\n" + "2. Number\\n" +"3. Character");
        int type = sc.nextInt();

        switch (shape) {
            case 1:
                squarePattern(type);
                break;
             
            default:
                break;
        }
    }    
}