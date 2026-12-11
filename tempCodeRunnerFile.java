public class J0153 {

    static int count = 0;

    static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2); // Time : O(2^n) every branch divide and sum up to the O(2^n) 
        //Space : O(n) 
    }

    static int fibCount(int n) {
        count++;
        if (n <= 1) return n;
        return fibCount(n - 1) + fibCount(n - 2); 
    }

    static int power(int x, int n) {
        if (n == 0) return 1;
        return x * power(x, n - 1);
    }

    static int digitSum(int n) {
        if (n == 0) return 0;
        return n % 10 + digitSum(n / 10);
    }

    public static void main(String[] args) {
        System.out.println(fib(6));                     // P1 0 1 1 2 3 5 8 Answer : 8
        System.out.println(power(2, 5));             // P2 2^5 = 2 * power(2,4) = 2 * 2 * power(2,3) = 2 * 2 * 2 * power(2,2)
                                                          // = 2 * 2 * 2 * 2 * power(2,1) = 2 * 2 * 2 * 2 * 2  = 32
        System.out.println(digitSum(1234));            // P3  sum = 10
        // n = 1234 digitsum = 0
        // n = 123 digitsum = 4
        // n = 12 digitsum = 3+4=7
        // n = 1 digitsum = 7+2=9
        // n = 0 digitsum = 9+1 = 10

        count = 0;
        int r = fibCount(4);
        System.out.println(r + " " + count);            // P4 24 6
        //           4
        //      3        2
        //    2   1    1  0
        //   1 0 0 -1 0 -1

        // System.out.println(power(2, -1));            // P5 on uncommented no error or warning but on runtime stackoverflowexception
        // which was for sure because there is a base case but it checks only 0 not negetives 
    }
}