package powerFunction;/*
Given two integers x and n, write a function to determine xn.

Example 1 :
Input :

x = 2, n = 3

Output :

8
 */

public class Main {
    public static void main(String[] args) {

        System.out.println(power(2,3));

    }

    static int power(int x, int n) {

        if (n == 0 ) {
            return 1;
        }

        return x * power(x, n - 1);

    }

    // time and space complexity is O(n)
}
