package Collection_Framework;

import java.util.*;

//Collection_Framework 
//      1. Vector
public class Vector_1 {
    public static void main(String[] args) {
        Vector<Integer> vec = new Vector<Integer>(); // Syntax
        // Vector <Integer> vec_1 ;                                                 //empty values
        // Vector<Integer> vec_2 = new Vector<Integer>(3, 0);                       //size and fix val
        // Vector<Integer> vec_3 = new Vector<Integer>(Arrays.asList(1, 2, 3));     //with values          

        vec.add(2);
        vec.add(5);
        vec.add(9);
        vec.add(8);

        System.out.println(vec);
        // also we have For each loop, but in which i,j iterater does not have index .
        // they have idx values
        // for(int i : vec) {
        //     System.out.println(i);
        // }

        //Vector functions 
        System.out.println("size :" + vec.size());
        System.out.println("capacity:" + vec.capacity());
        // vec.push_back(25);  not working
        
    }

}