/*
Problem Statement
Check whether an array arr[] of size N is sorted in non-decreasing order.

Example 1 :
Input:
N = 5
arr[] = {1, 2, 3, 4, 5}
Output: 1
Explanation: The given array is sorted.
 */

public class Main {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5};
        System.out.println(isSortedHelper(arr, arr.length));

    }

    static boolean isSortedHelper(int[] arr, int n) {


        //base case
        if (n <= 1){
            return true;
        }

        //check if array is already sorted
        if (arr[n - 2] > arr[ n - 1]) {
            return false;
        }

        return isSortedHelper(arr, n - 1);

        //time complexity is O(n)
    }
}
