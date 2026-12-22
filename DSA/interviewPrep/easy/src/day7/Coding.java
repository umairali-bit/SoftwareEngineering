package day7;

/*
A bank charges a 2% transaction fee on transfers exceeding $500. Transfers of $500 or less are free.

Implement the following method:
static double transfer(double balance, double amount)

Requirements:
- Reject negative balances.
- Reject zero or negative transfer amounts.
- Apply a 2% fee if the transfer amount exceeds $500.
- Reject the transaction if the balance cannot cover both the amount and the fee.
- Return -1 for rejected transactions.
- Return the remaining balance for successful transactions.


Test cases:
Balance	Transfer amount	Expected result
1000	            600	    388
1000	            500	    500
1000	            200	    800
600	                600	    -1
1000	            -100	-1
1000	              0	    -1
-500	              100	-1
500	                  500	0

What are the time and space complexities of your implementation?

 */

public class Coding {

    public static void main(String[] args) {

        System.out.println(transfer(-500, 100));

    }

    static double transfer(double balance, double amount) {

        if (balance < 0 || amount <= 0) {
            return -1;
        }

        if (amount > 500) {
            amount += amount * 0.02;
        }

        if (amount > balance) {
            return -1;
        }

        balance -= amount;

        return balance;


    }

    /*
    Time complexity: O(1) — a constant number of operations.

    Space complexity: O(1) — no additional data structures are created.
     */

}
