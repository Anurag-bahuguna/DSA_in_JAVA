
public class decimalToBinary {
    // public static int decimalToBinary(int decNum) {                                                          
    //     // decimal To Binary
    //     int ans = 0;    // Binary number
    //     int pow = 1; // 10^0 

    //     while (decNum > 0) {
    //         int rem = decNum % 2 ;  // reminder
    //         decNum = decNum /2 ;  // Updatation of loop & it gives Quatiant
            
    //         ans += (rem * pow);    // to Calculate Backward number.
    //         pow = pow * 10;        // to Update pow 10^0 -> 10^1
    //     }
    //     return ans;
    // }
    // public static void main(String[] args) {
    //     int decNum = 5;
    //     int binary = decimalToBinary(decNum);
    //     System.out.println(binary);

    // }
    

    // Q wap to print binary number from 1 to 10
    public static void decimalToBinary(int decNum) {
        // decimal To Binary
        int ans = 0;    // Binary number
        int pow = 1; // 10^0 

        while (decNum > 0) {
            int rem = decNum % 2 ;  // reminder
            decNum = decNum /2 ;  // Updatation of loop & it gives Quatiant
            
            ans += (rem * pow);    // to Calculate Backward number.
            pow = pow * 10;        // to Update pow 10^0 -> 10^1
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        for (int i=0; i < 10; i++) {
            decimalToBinary(i);     // giving i as input of decNum
        }
        

    }
}
