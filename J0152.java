public class J0152 {

    //For factorial
    static int fact(int n) {
        if (n == 0) return 1;
        return n * fact(n - 1);
    }

    //For sum 1 -> n
    static int sum(int n) {
        if (n == 0) return 0;
        return n + sum(n - 1);
    }

    //To count n -> 0
    static void down(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        down(n - 1);
    }

    //
    static void up(int n) {
        if (n == 0) return;
        up(n - 1);
        System.out.print(n + " ");
    }

    static void both(int n) {
        if (n == 0) return;
        System.out.print("in" + n + " ");
        both(n - 1);
        System.out.print("out" + n + " ");
    }

    // static int bad(int n) {
    //     return n * bad(n - 1);
    // }

    public static void main(String[] args) {
        System.out.println(fact(5));      // P1 120
        System.out.println(sum(4));       // P2 10
        down(3);                          // P3 3 2 1 
        System.out.println();
        up(3);                            // P4 1 2 3
        System.out.println();
        both(2);                          // P5 in2 in1 out1 out2
        System.out.println();
        // System.out.println(bad(3));    // P6 Infinite running no base class
    }
}
//Output : 
// 120
// 10
// 3 2 1 
// 1 2 3 
// in2 in1 out1 out2 