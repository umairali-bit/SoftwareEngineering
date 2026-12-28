/*
Given three numbers x, n and p, compute (xn) % p.

Example 1 :
Input:
x = 2.00000, n = 10, p = 500
Output:
24.00000
Explanation:
(x^n)%p = (2.00000^10)%500 = 1024.00000%500 = 24.00000
 */

public class Practice {

    public double myPow(double x, int n, int p) {

        return fastPower(x, (long) n) % p;
    }

    static double fastPower(double x, long n) {

        if (n == 0) {
            return 1;
        }

        if (n < 0) {
            return fastPower(1 / x, -n);
        }

        if (n % 2 == 0) {
            return fastPower(x * x, n / 2);
        } else {
            return x * fastPower(x, n - 1);
        }
    }

    // time and space complexity is O(log n)
}
