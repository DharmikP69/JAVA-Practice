public class J0155 {

    static int linear(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) return i;
        }
        return -1;
        //TC :- O(n) Array travarsel
        //SC :- O(1) No variable declared
    }

    static int binary(int[] a, int target) {
        int low = 0, high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;  // P6 : low + high may exceed the int limit so we use high - low instead of high
            if (a[mid] == target) return mid;
            if (a[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
        //TC :- O(log n) Halves every time
        //SC :- O(1) just constan space only two variable is declared
    }

    static int binaryRec(int[] a, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (a[mid] == target) return mid;
        if (a[mid] < target) return binaryRec(a, target, mid + 1, high);
        return binaryRec(a, target, low, mid - 1);
        //TC :- O(log n) Halves every time
        //SC :- O(log n) Stack calls 
    }

    public static void main(String[] args) {
        int[] a = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

        System.out.println(linear(a, 23));                       // P1 5 linear search
        System.out.println(binary(a, 23));                       // P2 5 first halves at 16 then array 16 to 91 then array halves in 
         //Array                                        low      high
        //{2, 5, 8, 12, 16, 23, 38, 56, 72, 91}         0        9
        //{16, 23, 38, 56, 72, 91}                      4        9
        //{23, 38}                                      5        6
        //{23}                                          5        5               
        System.out.println(binary(a, 7));                        // P3 -1 not in array
         //Step       Array                                 low        high
        // 0     {2, 5, 8, 12, 16, 23, 38, 56, 72, 91}      0           4
        // 1     {2, 5, 8, 12}                              0           3
        // 2     {5, 8, 12}                                 1           3
        // 3     {8, 12}                                    2           3
        // 4     {}                                         not in the array
     

        System.out.println(binaryRec(a, 91, 0, a.length - 1));   // P4 9
        //Step       Array                                 low        high
        // 0     {2, 5, 8, 12, 16, 23, 38, 56, 72, 91}      0           9
        // 1     {16, 23, 38, 56, 72, 91}                   4           9
        // 2     {38, 56, 72, 91}                           6           9
        // 3     {56, 72, 91}                               7           9
        // 4     {72, 91}                                   8           9
        // 5     {91}                                       9           9  
        int[] unsorted = {5, 2, 9, 1};
        System.out.println(binary(unsorted, 5));                 // P5 -1
        // Array         low   high   mid 
        //{5, 2, 9, 1}    0      3     1
        //{2, 9, 1}       After the first iteration the 5 was removed cause arr[mid] > 5 so the left side of mis is ignored

        //The reason of binary search not work on unsorted array :
        //The binary search halves array by predicting the that the target will be left or right mid if target will smaller
        //then array halves in left side and right part will be ignored and if target is greater then mid then left part of
        //array will ignore but in unsorted array we can not say that if thr target is on the right side or left side of the array  
        //Hence the binary search only works on sorted array cause it is predicet that's the target will be on left side or right side of mid.
    }
}
//Output :
// 5
// 5
// -1
// 9
// -1