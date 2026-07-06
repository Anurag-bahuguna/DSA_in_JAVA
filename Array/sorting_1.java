package Array;
import java.util.Collections;
import java.util.Arrays;

//basic in buit sorting
public class sorting_1 {
    public static void main(String[] args) {
        int arr[] = {5,6,2,8,6,9,1,19,16};
        
        int i=0;
        while(i< arr.length) {
            System.out.print(arr[i]);
            i++;
        }
        System.out.println();
        Arrays.sort(arr);
        
        
        for (int j=0 ; j < arr.length; j++) {
            System.out.print(arr[j]);
        }
    }
}
