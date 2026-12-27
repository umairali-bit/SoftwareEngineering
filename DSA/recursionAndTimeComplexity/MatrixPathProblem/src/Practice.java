/*
Problem Statement
Count every path that can lead from the top left to the bottom right of a M X N matrix,
with the restriction that you can only move right or down from each cell

Example 1 :
Input:

M = 2, N = 2

Output:

2

Explanation:

There are only two paths
(0, 0) -> (0, 1) -> (1, 1)
(0, 0) -> (1, 0) -> (1, 1)

 */

public class Practice {

    public static void main(String[] args) {

        System.out.println(numberOfPaths(3,3));

    }

    static int numberOfPaths(int n, int m) {

        if (n == 1 || m == 1) {
            return 1;
        }

        return numberOfPaths(n - 1, m) + numberOfPaths(n, m - 1);
    }
}
