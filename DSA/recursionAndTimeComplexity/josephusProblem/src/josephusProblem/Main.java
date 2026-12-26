package josephusProblem;

/*
Problem Statement

Given a total of n people and the number k, which means that k-1 people are skipped and the kth person
is killed in a predetermined direction in a circle.
The count will begin at the k+1th individual after each operation.

The goal is to select a safe location within the circle so that, after performing these actions
starting from the first position within the circle, you are the only one left alive.
 */

public class Main {

    public static void main(String[] args) {

        System.out.println(josephusProblem(5,2));


    }

    static int josephusProblem(int n, int k){

//        base case
        if (n == 1) return 1;
        return (josephusProblem(n - 1, k ) + k) % n;


    }
}
