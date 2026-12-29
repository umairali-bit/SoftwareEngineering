package day2;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Coding {

    public static void main(String[] args) {

        String str = "swiss";
        System.out.println(firstNonRepeating(str));

    }

    static char firstNonRepeating(String str) {

        //base case

        if (str == null|| str.isEmpty()) {

            return '\0';

        }

//      Preserve the original character order
        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return '\0';
    }

    //time and space complexity = O(n)
}
