public class Main {

    public static void main(String[] args) {

        double a = 3.0;
        double b = 4.0;

        System.out.println(power(a,b));

        double c = 7;
        int d = 7;
        int m = 30;
        System.out.println(fastPower(c,d, m));
        
    }

    static double fastPower(double a, int b, int m) {

        if(b == 0) return 1;

        if (b < 0) return fastPower(1/a, Math.abs(b), m); //if b is negative

        if(b % 2 == 0) {
            return fastPower((a % m * a % m) % m, b / 2, m);
        } else {
            return (a % m * fastPower(a, b - 1, m) % m) % m;
        }
    }

    /*
    time complexity is O(log n)
     */

    static double power(double a , double b) {

        if (b == 0) {
            return 1;
        }

        return a * power(a, b - 1);
    }

    // time complexity = linear O(n) because f(a, b) is calling f(a , b - 1) and f(a, b - 1) is calling
    // f(a , b - 2) and so on and so forth


}
