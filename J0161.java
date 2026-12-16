import java.util.Arrays;

public class J0161 {

    static int comparisons = 0;

    static void quickSort(int[] a, int low, int high) {
        if (low >= high) return;
        int p = partition(a, low, high);
        quickSort(a, low, p - 1);
        quickSort(a, p + 1, high);
    }

    static int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (a[j] <= pivot) {
                i++;
                int t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }
        int t = a[i + 1];
        a[i + 1] = a[high];
        a[high] = t;
        return i + 1;
    }

    public static void main(String[] args) {
        int[][] tests = { {8, 3, 7, 1, 5}, {1, 2, 3, 4}, {4, 3, 2, 1}, {7}, {} };
        for (int[] t : tests) {
            comparisons = 0;
            quickSort(t, 0, t.length - 1);
            System.out.println(Arrays.toString(t) + " comparisons=" + comparisons);
        }
    }
}
//P1 : 
// [1, 3, 5, 7, 8] comparisons=6
// [1, 2, 3, 4] comparisons=6
// [1, 2, 3, 4] comparisons=6
// [7] comparisons=0
// [] comparisons=0 


//P2 : Dry run table for array [6,2,8,4,3] 
//Step	j Compare 	Result	i	State after step
//start - pivot=3     -     -1  [6,2,8,4,3]
// 1    0  6<=3      No     -1  [6,2,8,4,3]
// 2    1  2<=3     yes     0   [2,6,8,4,3]
// 3    2  8<=3      no     0   [2,6,8,4,3]
// 4    3  4<=3      no     0   [2,6,8,4,3]
//end   -   swap a[i] with pivot [2,3,8,4,6]


// P3 : Both array produce unbalanced recursion tree

//P4 : Time complexity
//   Best : 0(n log n)
//   Average : o(n log n)
//   Worst : o(n^2)
//   Space complexity : O(n)

//P5: Quick Sort uses extra memory for the recursion call stack: O(log n) on average and O(n) in the worst case.
//P6: Quick Sort is generally unstable; for {2a, 2b, 1} with last-element pivot 1, partition can produce {1, 2b, 2a}, changing the relative order of equal elements.