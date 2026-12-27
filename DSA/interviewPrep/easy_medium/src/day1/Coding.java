package day1;

/*
Write a method that returns the first character in a string that appears exactly once.

static char firstNonRepeating(String str) {

}

Requirements:
- Return the first non-repeating character.
- Preserve the original character order.
- Treat uppercase and lowercase characters as different.
- Return '\0' if the input is null, empty, or contains no non-repeating character.


 */

import java.util.LinkedHashMap;
import java.util.Map;

public class Coding {

    public static void main(String[] args) {

        String s = "swiss";
        System.out.println(firstNonRepeating(s));

    }

    static char firstNonRepeating(String str) {

        if (str == null || str.isEmpty()) {
            return '\0';
        }

        //linked hashmap preserves the original insertion order of characteristics
        Map<Character, Integer> map = new LinkedHashMap<>();

        // 1. Count occurrences of each character (case-sensitive by default)
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // 2. Find the first character with a count of 1
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return '\0';


    }
}
