package countOccurrences;

/*
Problem Statement
Create a function that counts the number of times a string (str2) appears in another string (str1).

Example 1 :
Input :
str1 = "hello world, hello universe"
str2 = 'hello'

Output :
2
 */

public class Practice {

    public static void main(String[] args) {

        String word = "hello world, hello universe";
        String text = "hello";

        System.out.println(countOccurrences(word, text));

    }

    public static int countOccurrences(String word, String text) {

        return countOccurrencesHelper(word, text, 0);
    }

    public static int countOccurrencesHelper(String word, String text, int i) {

        if (i > word.length() - text.length()) {
            return 0;
        }

        int match = word.startsWith(text, i) ? 1 : 0;


        return match + countOccurrencesHelper(word, text, i + 1);
    }

    //time and space complexity is O(n)
}
