package day8;

/*
Requirements:
- Return -1 if the balance is negative.
- Return -1 if the transfer amount is zero or negative.
- Apply a 2% transaction fee if the transfer amount exceeds $500.
- Transfers of $500 or less have no fee.
- Return -1 if the balance cannot cover the transfer amount and fee.
- Otherwise, return the remaining balance.
 */

public class Coding {

    public static void main(String[] args) {

        System.out.println(transfer(600, 600));

    }

    static double transfer(double balance, double amount) {

        if(balance < 0 || amount <= 0) {
            return -1;
        }

        if (amount > 500 ) {
            amount += 0.02 * amount;
        }

        if (amount > balance) {
            return -1;
        }

        return balance - amount;

    }

    //time and space complexity is O(n)
}
