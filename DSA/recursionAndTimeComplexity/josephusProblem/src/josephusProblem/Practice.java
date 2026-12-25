package josephusProblem;

public class Practice {

    public static void main(String[] args) {

        System.out.println(josephusProblem(5,2));

    }

    static int josephusProblem(int n, int k){

        if (n == 1) {
            return 0;
        }

        return (josephusProblem(n -1, k) + k) % n;
    }


}
