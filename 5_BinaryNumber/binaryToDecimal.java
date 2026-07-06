public class binaryToDecimal {

    public static void binaryToDecimal(int binNum) {
        int ans = 0 ;
        int  pow = 1; //2^0
        while (binNum > 0) {
            int rem = binNum % 10 ;     // reminder 
            ans += binNum * pow ;
            binNum /=10;
            pow *= 2;
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        int binNum = 101;
        binaryToDecimal(binNum);
    }
}
