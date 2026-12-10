public class Main {

    public static void main(String[] args) {

        String s = "abc";
        printAllSubsets(s);

    }

    static void printAllSubsets(String s) {

        printAllSubsets(s, 0,"");

    }

    static void printAllSubsets(String s, int i, String cur) {

        //  base case
        if (i == s.length()) {
            System.out.println(cur);
            return;
        }

        printAllSubsets(s, i+1, cur+s.charAt(i));
        printAllSubsets(s, i+1, cur);





    }
}
