package Collection_Framework;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
    //ArrayList syntax : 
                    //  ArrayList<type> name = new ArrayList<Integer>();
                    // new is used to create list
public class ArrayList_1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        
        // ArrayList<String> list2 = new ArrayList<String>();
        // ArrayList<Boolean> list3 = new ArrayList<>();

        // operations 
        //1. add elements : by using an method .add(element)
        list.add(1);
        list.add(3);
        list.add(5);
        System.out.println(list);
        
        //2. get element
        System.out.println(list.get(0));

        // add element in between
        list.add(0, 0 );
        System.out.println(list);

        //set element
        list.set(3,7);
        System.out.println(list);

        //delete element
        list.remove(3);
        System.out.println(list);

        //size
        System.out.println(list.size());
        System.out.println();
        //loops
        for (int i=0; i <list.size(); i++) {
            System.out.println(list.get(i));
        }

        //Sorting 
        Collections.sort(list);
        System.out.println(list);
    }
}




// package Array;
// import java.util.Collections;
// import java.util.ArrayList;

// public class pairSum_algo {
//     public static ArrayList<Integer> pairSum(ArrayList<Integer> nums, int target) {
//         ArrayList<Integer> ans = new ArrayList<Integer>();
        
//         return ans;
//     }

//     public static void main(String[] args) {
//         ArrayList<Integer> nums = new ArrayList<>(java.util.Arrays.asList(2, 7, 11, 15));
//     } 
// }