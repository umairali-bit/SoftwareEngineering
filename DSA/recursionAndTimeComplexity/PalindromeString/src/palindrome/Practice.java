package palindrome;

/*
Problem Statement
Given a string S, check if it is palindrome or not.

Example 1 :
Input: S = "racecar"
Output: 1
Explanation: S is a palindrome
 */

public class Practice {

    public static void main(String[] args) {

        String str = "racecar";
        System.out.println(isPalindrome(str));

    }

    static boolean isPalindrome(String str) {

        return isPalindromeHelper(str, 0, str.length() - 1);

    }

    static boolean isPalindromeHelper(String str, int l, int r) {

        if (l >= r) {
            return true;

        }

        if (str.charAt(l) == str.charAt(r)) {
            return isPalindromeHelper(str, l + 1, r - 1);
        }

        return false;

    }

    //time complexity is O(n)
}
