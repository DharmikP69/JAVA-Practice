import java.util.Arrays;

public class J0154 {

    static int calls = 0;

    static long fibMemo(int n, long[] memo) {
        calls++;
        if (n <= 1) return n; // If n == 0 return 0 OR If n == 1 return 1
        if (memo[n] != -1) return memo[n]; // If mamo array have value other than -1 then return that value if value is -1
        // then calculate the previous and use that to calculate req. value. 
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];

        //P5 :
        //Time complexity : O(n)  -> each memo[i] is computed once; 2n - 1 calls in total
        //Space complexity: O(n)  -> memo array of size n+1, plus recursion stack depth n

        //P6 : In recursion tree at every level grows double 1 2 4 8 16 ... till 2^n but in this case every thing or every thing is
        // calculated once and stored and they are reused when need so this thing brought TC from O(2^n) to O(n)
    }

    static int stairs(int n, int[] memo) {
        if (n <= 1) return 1;
        if (memo[n] != 0) return memo[n];
        memo[n] = stairs(n - 1, memo) + stairs(n - 2, memo);
        return memo[n];
    }

    // step in memoization = 2n - 1;

    public static void main(String[] args) {
        long[] m1 = new long[6];
        Arrays.fill(m1, -1); //m1 = [-1,-1,-1,-1,-1,-1]
        // Call     memo
        //  0     [-1,-1,-1,-1,-1,-1]
        //  1     [-1,-1,-1,-1,-1,-1] memo[5] waits for memo[4] and memo[3]
        //  2     [-1,-1,-1,-1,-1,-1] memo[4] waits for memo[2] and memo[3]
        //  3     [-1,-1,-1,-1,-1,-1] memo[3] waits for memo[2] and memo[1] memo[1] returns 1
        //  4     [-1,-1,-1,-1,-1,-1] memo[2] waits for memo[1] and memo[0] memo[0] and memo[1] will return the 0 and 1 respectively
        //  5     [-1,-1,-1,-1,-1,-1] memo[2] = 0 + 1 = 1
        //  6     [-1,-1,1,-1,-1,-1] memo[3] = memo[2] + memo[1] = 1 + 1 = 2
        //  7     [-1,-1,1,2,3,-1] memo[4] = memo[3] + memo[2] = 2 + 1 = 3
        //  8     [-1,-1,1,2,3,5] memo[5] = memo[4] + memo[3] = 3 + 2 = 5
        calls = 0;
        System.out.println(fibMemo(5, m1) + " " + calls);      // P1  5 9
        System.out.println(Arrays.toString(m1));                // P2 [-1,-1,1,2,3,5]

        long[] m2 = new long[41];
        Arrays.fill(m2, -1);
        calls = 0;
        System.out.println(fibMemo(40, m2) + " " + calls);     // P3 102334155 79

        System.out.println(stairs(5, new int[6]));              // P4 8 same like fibmemo but here 0 instead of -1
    }
}
//Output:
// 5 9
// [-1, -1, 1, 2, 3, 5]
// 102334155 79
// 8