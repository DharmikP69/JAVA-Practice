import java.util.Arrays;

public class J0157 {

    static int bubbleSort(int[] a) {
        int comparisons = 0;
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;       //work like a flag so if it already swapped then stop to swap another time
            for (int j = 0; j < n - 1 - i; j++) {
                comparisons++;
                if (a[j] > a[j + 1]) {     // check the j and j+1 element and is not in correcty order then swap
                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
        return comparisons;
    }

    public static void main(String[] args) {
        int[][] tests = { { 5, 1, 4, 2 },  //[1,2,4,5] comperisons=6
                          { 1, 2, 3, 4 },  //[1,2,3,4] comperisons=3
                          { 4, 3, 2, 1 },  //[1,2,3,4] comperisons=6
                          { 7 },  //[7] comperisons=0
                          {}  //[] comperisons=0
                        };
        for (int[] t : tests) {
            int c = bubbleSort(t);
            System.out.println(Arrays.toString(t) + " comparisons=" + c);
        }
    }
}
// Output :
//[1, 2, 4, 5] comparisons=6
// [1, 2, 3, 4] comparisons=3
// [1, 2, 3, 4] comparisons=6
// [7] comparisons=0
// [] comparisons=0
//Dry run:
// Array : {4,3,2,1}
// Pass j compared values swap? Array
// 0 0 4 > 3 yes [3,4,2,1]
// 0 1 4 > 2 yes [3,2,4,1]
// 0 2 4 > 1 yes [3,2,1,4]
// 1 0 3 > 2 yes [2,3,1,4]
// 1 1 3 > 1 yes [2,1,3,4]
// 2 0 2 > 1 yes [1,2,3,4]
//
//Time complexity : O(n^2) nested loops {worst case}
//Time complexity : O(n) sorted order {one time traversal to check and compare}
//Space complexity : O(1) edit values in array itself


//P3 : in the ith pass last ith elements will be in correct order so n - 1 - i
//P4 : 3 just comaper all adjecnets
//P6 : stable it just use >