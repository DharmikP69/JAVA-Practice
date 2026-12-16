import java.util.Arrays;

public class J0158 {

    static int[] selectionSort(int[] a) {
        int comparisons = 0;
        int swaps = 0;
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (a[j] < a[min]) {
                    min = j;
                }
            }
            if (min != i) {
                int t = a[i];
                a[i] = a[min];
                a[min] = t;
                swaps++;
            }
        }
        return new int[] { comparisons, swaps };
    }

    public static void main(String[] args) {
        int[][] tests = { {7, 4, 9, 2}, {1, 2, 3, 4}, {4, 3, 2, 1}, {7}, {} };
        for (int[] t : tests) {
            int[] r = selectionSort(t);
            System.out.println(Arrays.toString(t)
                + " comparisons=" + r[0] + " swaps=" + r[1]);
        }
    }
}
//Prediction : 
// {7, 4, 9, 2} -> {2,4,7,9} comparisons=6 swaps=2
// {1, 2, 3, 4} -> {1,2,3,4} comparisons=6 swaps=0
// {1, 2, 3, 4} -> comparisons=6 swaps=2
// {7} -> comparisons=0 swaps=0
// {} -> comparisons=0 swaps=0
//P1 : 
//Output : 
// [2, 4, 7, 9] comparisons=6 swaps=2
// [1, 2, 3, 4] comparisons=6 swaps=0
// [1, 2, 3, 4] comparisons=6 swaps=2
// [7] comparisons=0 swaps=0
// [] comparisons=0 swaps=0

//P2 : 
//Array : {4,3,2,1}
//Dry run : 
//Pass(i)	j	    Compare	        (min index after)	   State after step
//   0      1    a[0] vs a[1]              1                  [4,3,2,1]
//   0      2    a[2] vs a[1]              2                  [4,3,2,1]
//   0      3    a[3] vs a[1]              3                  [4,3,2,1]
//   0    swap         -                   -                  [1,3,2,4]
//   1      2    a[2] vs a[1]              2                  [1,3,2,4]
//   1      3    a[2] vs a[3]              3                  [1,3,2,4]
//   1    swap         -                   -                  [1,2,3,4]
//   2      3    a[2] vs a[3]              3                  [1,2,3,4]

//P3 : In selection sort we serach the smallest element and put that in it's positions so for array [1,2,3,4] it's make 6 
//     comaprioson to find small element in every pass

//P4 : Maximum swap : n-1


//P5 : Case	Time Complexity	Reason
// Best Case	O(n^2)	Even if the array is already sorted, selection sort compares every remaining element to find the minimum element.
// Average Case	O(n^2)	It performs approximately \(n(n-1)/2\) comparisons on average.
// Worst Case	O(n^2)	Even if the array is in reverse order, it performs the same number of comparisons.
// Space complexity : O(1) 

//P6 : Not stable
//P2 redone : 
// 0	start	min = 0	-	0	[4, 3, 2, 1]
// 0	1	  a[1] vs a[0]: 3 < 4	yes	1	[4, 3, 2, 1]
// 0	2	  a[2] vs a[1]: 2 < 3	yes	2	[4, 3, 2, 1]
// 0	3	  a[3] vs a[2]: 1 < 2	yes	3	[4, 3, 2, 1]
// 0	swap	swap a[0] and a[3]	-	3	[1, 3, 2, 4]
// 1	start	min = 1	-	1	[1, 3, 2, 4]
// 1	2	  a[2] vs a[1]: 2 < 3	yes	2	[1, 3, 2, 4]
// 1	3	  a[3] vs a[2]: 4 < 2	no	2	[1, 3, 2, 4]
// 1	swap	swap a[1] and a[2]	-	2	[1, 2, 3, 4]
// 2	start	min = 2	-	2	[1, 2, 3, 4]
// 2	3	  a[3] vs a[2]: 4 < 3	no	2	[1, 2, 3, 4]
// 2	swap	min == i, no swap	-	2	[1, 2, 3, 4]



//Array : [3,1,2]
// Pass    j      Compare          min      array
//   0    start   min = 0           0       [3,1,2]
//   0     1      a[1] vs a[0]      1       [3,1,2]
//   0     2      a[2] vs a[1]      1       [3,1,2]
//   0   swap     swap(a[0],a[1])   1       [1,3,2]
//   1   start    min = 1           1       [1,3,2]
//   1     2      a[2] vs a[1]      2       [1,3,2]
//   1    swap    swap(a[2],a[1])   2       [1,2,3]