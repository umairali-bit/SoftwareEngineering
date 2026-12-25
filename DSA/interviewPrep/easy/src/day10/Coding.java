package day10;

public class Coding {

    public static void main(String[] args) {

        System.out.println(internationalTransfer(10000,10000));

    }

    static double internationalTransfer(double balance, double amount) {

        if (balance < 0 || amount <= 0) {
            return -1;
        }

        double fee = 0.0;

        if (amount <= 1000) {
            fee = 5;

        } else if (amount <= 5000) {
            fee = 0.02 * amount;

        } else if (amount > 5000) {
            fee = 0.03 * amount;
        }

        double totalDeduction = fee + amount;

        if (balance < totalDeduction) {
            return -1;
        }

        balance -= totalDeduction;

        return balance;


        //space complexity and time complexity is 0(1)


    }
}
