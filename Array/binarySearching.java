package Array;
// Book Allocation or Allocate Books Problem

public class binarySearching {

    public static boolean isValid(int arr[],int m,int n, int maxAllowedPages) {
        int studentCount = 1; // Start with one student
        int pagesAllocated = 0; // Pages allocated to the current student

        for (int i = 0; i < n; i++) {
            // If adding the current book exceeds the max allowed pages
            if (pagesAllocated + arr[i] > maxAllowedPages) {
                studentCount++; // Allocate to a new student
                pagesAllocated = arr[i]; // Start with the current book
                if (studentCount > m) { // If we exceed the number of students
                    return false;
                }
            } else {
                pagesAllocated += arr[i]; // Add to the current student's allocation
            }
        }
        return studentCount > m ? false : true; // Return true if within student limit
    }
    public static int allocateBooks(int arr[],int m,int n) {
        if (m > n) {
            return -1; // Not enough books for students
        }

        int sum =0;
        for (int i=0; i<n; i++) {
            sum += arr[i];
        }
        int st = 0;     // Minimum pages   // range of possible  pages
        int end = sum; // Maximum pages
        int ans = -1;

        while (st <= end) {
            int mid = st + (end - st) / 2;
            if (isValid(arr, n, m, mid)) {
                ans = mid; end = mid - 1;
            } else {
                st = mid + 1;
            }
            return ans;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {2,1,3,4};
        int n = 4;
        int m= 2; // Number of students
        int ans = allocateBooks(arr, n, m);
        System.out.println("Minimum number of pages: " + ans);
    }
}


class Solution {
    public boolean isFreqSame(int freq1[], int freq2[]) {
        for (int i=0; i<26; i++) {
            if(freq1[i] != freq2[i]) {
                return false;
            }
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        int freq[] = new int[26];

        for (int i=0; i<s1.length(); i++) {
            freq[s1[i] - 'a']++ ;
        }
        int windSize = s1.length();

        for (int i=0; i<s1.length(); i++) {
            int windInx= 0 ;
            int idx= i;
            int windFreq[] = new int[26];

            while (windInt < windSize && idx < s2.length()) {
                windFreq[s2[idx] - 'a']++;
                windIdx++; idx++;
            }

            if (isFreqSame(freq, windFreq)) {
                return true;
            }
        }
        return false;
    }
}