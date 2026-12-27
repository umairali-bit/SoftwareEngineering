package firstNonRepeatingChar;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String str = "swiss";
        System.out.println(firstNonRepeatingChar(str));


    }

    static char firstNonRepeatingChar(String str) {

        if (str == null || str.isEmpty()) {
            return '\0';
        }

        Map<Character, Integer> map = new HashMap<>();

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if(entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return '\0';
    }

    //the time and space complexity here is O(n)
}
