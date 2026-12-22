//Approch : 
// 1. Pivot: Choose the last element of the array (arr[high]) as the pivot.
// 2. Partition: Use two pointers, i and j. Pointer j scans the array, while i tracks the boundary of elements smaller than or equal to the pivot. If arr[j] <= pivot, increment i and swap arr[i] with arr[j].
// 3. Invariant:
//    - i: Last index of elements smaller than or equal to the pivot.
//    - j: Current element being checked.
//    - Elements from low to i are <= pivot.
//    - Elements from i+1 to j-1 are > pivot.
//    - Elements from j to high-1 are not yet checked.
// 4. Final Step: Swap the pivot with arr[i+1] and return i+1 as its correct position.
import java.util.Arrays;

public class J0175 {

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
    static void run(String label, int[] arr) {
        quickSort(arr, 0, arr.length - 1);
        System.out.println(label + ": " + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        run("P1", new int[]{10, 7, 8, 9, 1, 5});             // expected [1, 5, 7, 8, 9, 10]
        run("P2", new int[]{38, 27, 43, 3, 9, 82, 10});      // expected [3, 9, 10, 27, 38, 43, 82]
        run("P3", new int[]{1});                              // expected [1]
        run("P4", new int[]{});                               // expected []
        run("P5", new int[]{2, 1});                           // expected [1, 2]
        run("P6", new int[]{5, 5, 5, 5});                     // expected [5, 5, 5, 5]
        run("P7", new int[]{1, 2, 3, 4, 5, 6});               // expected [1, 2, 3, 4, 5, 6]
        run("P8", new int[]{6, 5, 4, 3, 2, 1});               // expected [1, 2, 3, 4, 5, 6]
        run("P9", new int[]{-3, 5, -1, 0, 2});                // expected [-3, -1, 0, 2, 5]
        run("E1", new int[]{1,2,6,5,8,9,7,10});
        run("E2", new int[]{2,2,2,1,1,1,0,0,0});
        run("E3", new int[]{0,0,0,0,0,0});
    }
}
//Outpyut : 
// P1: [1, 5, 7, 8, 9, 10]
// P2: [3, 9, 10, 27, 38, 43, 82]
// P3: [1]
// P4: []
// P5: [1, 2]
// P6: [5, 5, 5, 5]
// P7: [1, 2, 3, 4, 5, 6]
// P8: [1, 2, 3, 4, 5, 6]
// P9: [-3, -1, 0, 2, 5]

//Time : Best Case	O(n log n)	Pivot divides the array into two nearly equal halves.
// Average Case	O(n log n)	Partitions are reasonably balanced on average.
// Worst Case	O(n^2)	Pivot is always the smallest or largest element, creating highly unbalanced partitions.
//Space : - Best/Average: O(log n) – recursion stack for balanced partitions.
// Worst: O(n) – recursion stack becomes deep when partitions are highly unbalanced.

//Table : 
// Step	i	j	Compared element	Action	Array
// Initial	-1	-	-	-	{10, 7, 8, 9, 1, 5}
// 1	-1	0	10 ≤ 5? No	No swap	{10, 7, 8, 9, 1, 5}
// 2	-1	1	7 ≤ 5? No	No swap	{10, 7, 8, 9, 1, 5}
// 3	-1	2	8 ≤ 5? No	No swap	{10, 7, 8, 9, 1, 5}
// 4	-1	3	9 ≤ 5? No	No swap	{10, 7, 8, 9, 1, 5}
// 5	0	4	1 ≤ 5? Yes	Swap 10 and 1	{1, 7, 8, 9, 10, 5}
// Final	0	-	Pivot = 5	Swap 7 and 5	{1, 5, 8, 9, 10, 7}

// E1: [1, 2, 5, 6, 7, 8, 9, 10]
// E2: [0, 0, 0, 1, 1, 1, 2, 2, 2]
// E3: [0, 0, 0, 0, 0, 0]