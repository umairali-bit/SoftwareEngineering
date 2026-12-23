package paractice;

/*
Problem Statement
Write a program to find Nth Fibonacci number.

The integers in the following order are the Fibonacci numbers:
0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144.
 */

public class Main {

    public static void main(String[] args) {

        System.out.println(fib(34));



    }

    static int fib(int n){

        if (n <= 1) {
            return n;
        }

        return fib(n-1) + fib(n-2);
    }
}
