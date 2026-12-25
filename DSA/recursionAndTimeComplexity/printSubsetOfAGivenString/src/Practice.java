/*
Problem Statement
Given a string, write a program to output every non-empty substring of the given string in a Lexographically sorted order.



Note: Here we will not consider an empty string as the subset of a String

Example 1 :
Input: s = abc
Output: [a, ab, abc, ac, b, bc, c]
 */

import java.util.ArrayList;
import java.util.List;

public class Practice {

    public static void main(String[] args) {

        System.out.println(findSubstring("abc"));
    }


    static List<String> findSubstring(String s) {

        List<String> result = new ArrayList<>();

        printAllSubsets(s, 0, "", result);

        return result;


    }

    static void printAllSubsets(String s, int i, String cur, List<String> result) {

        if (i == s.length()) {

            if (!cur.isEmpty()) {
                result.add(cur);
            }

            return;
        }

        printAllSubsets(s, i+1, cur + s.charAt(i), result);
        printAllSubsets(s, i+1, cur, result);
    }
}
