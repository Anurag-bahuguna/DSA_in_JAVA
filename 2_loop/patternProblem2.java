public class patternProblem2 {

    public static void trianglePattern(){
        for(int i=0; i<=4; i++){
            for (int j=0; j<i+1; j++) {
                System.out.print("*" + ' ');
            }
            System.out.println();
        }
    }
     
    // Q each line print only same 
    public static void trianglePattern_Q1(){
        for(int i=1; i<=4; i++){
            for (int j=1; j<i+1; j++) {
                System.out.print(i + " ");          /*note : if i & j is start from 0 then -> (i+1) + " " */
            }
            System.out.println();
        }
    }
    // Q each line start with 1
    public static void trianglePattern_Q2(){
        for(int i=1; i<=4; i++){                /*note : if i is starat from 0 or 1 , there is no effect on proagram */
            for (int j=1; j<i+1; j++) {
                System.out.print(j + " ");          
            }
            System.out.println();
        }
    }


    //Q WAP to make reverseTrianglePattern.  /* or also called right half-pyramid or number- decrasing right half pyramid */
    public static void reverseTrianglePattern() {
        int n = 4;
        for(int i=0; i<=n; i++){
            for (int j=i+1; j>0; j--) {
                System.out.print(j + " ");          
            }
            System.out.println();
        } 
    }

    // Q wap to print Inverted Right Pyramid
    public static void InvertedRightPyramid() {
        for (int i=4; i>0; i--) {
            for (int j=0; j<i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
         /*or similar for number */
     // Q wap to print Inverted Right Pyramid
    public static void InvertedRightPyramid_num() {
        for (int i=4; i>0; i--) {
            for (int j=0; j<i; j++) {
                System.out.print(j+1 + " ");
            }
            System.out.println();
        }
    }
     // Q wap to print Inverted Right Pyramid
     /*Multiple Inner Loops */
    public static void InvertedLeftPyramid_num(int n) {
        for (int i=0; i<n; i++) {
            for (int j=0; j<i; j++) { //i times to print space 
                System.out.println(" "); 
            }
            for(int j=0; j<n-i; j++) {
                System.out.print(i+1);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int n = 5;
        // trianglePattern();
        // trianglePattern_Q1();
        // trianglePattern_Q2();
        // reverseTrianglePattern();
        // InvertedRightPyramid_num();
        InvertedLeftPyramid_num(n);
    }
}
