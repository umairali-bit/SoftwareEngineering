package day9;

public class Coding {

    public static void main(String[] args) {

        System.out.println(withdraw(2000, 1000));

    }

    static double withdraw(double balance, double amount) {

        if (balance < 0 || amount <= 0) {

            return -1;
        }

        double fee = 0.0;

        if (amount > 1000) {
            fee = 0.03 * amount;
        } else if (amount > 500) {
            fee = 0.02 * amount;
        }

        double totalDeduction = fee + amount;

        if (totalDeduction > balance) {
            return -1;
        }

        return balance - totalDeduction;

    }

    //time and space complexity is O(1)
}
