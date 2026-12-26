package countOccurrences;

public class Main {

    public static void main(String[] args) {

        String s = "ababbabac";
        String t = "aba";

        System.out.println(countOccurrences(s, t));
    }

    static int countOccurrences(String s, String t) {

        return countOccurrencesHelper(s, t, 0);
    }

    static int countOccurrencesHelper(String s, String t, int i) {

        // Base case
        if (i > s.length() - t.length()) {
            return 0;
        }

        // Check for a match
        int match = s.startsWith(t, i) ? 1 : 0;

        // Recursive call
        return match + countOccurrencesHelper(s, t, i + 1);
    }
}

    // time and space complexity is O(n)



