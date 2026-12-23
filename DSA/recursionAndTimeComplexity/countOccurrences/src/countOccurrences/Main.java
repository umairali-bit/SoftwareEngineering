package countOccurrences;

public class Main {

    public static void main(String[] args) {

        String s = "ababbabac";
        String t = "aba";

        System.out.println(countOccurrences(t, s));

    }

    static int countOccurrences(String t, String s) {

        return countOccurrencesHelper(t,s,0);

    }

    static int countOccurrencesHelper(String t, String s, int i) {
        if(i > s.length() - t.length()) {

            return 0;

        }

//        check if t matches s starting at index i
        int match = s.startsWith(t, i) ? 1 : 0;

//        add this match (1 or 0) to the count from the rest of the String
        return match + countOccurrencesHelper(t, s.substring(i + t.length()), i + 1);

    }


}
