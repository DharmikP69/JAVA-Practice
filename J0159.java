import java.util.Arrays;

public class J0159 {

    static int[] insertionSort(int[] a) {
        int comparisons = 0;
        int shifts = 0;
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;

                if (a[j] > key) {
                    a[j + 1] = a[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
        return new int[] { comparisons, shifts };
    }

    public static void main(String[] args) {
        int[][] tests = { {5, 2, 4, 1}, {1, 2, 3, 4}, {4, 3, 2, 1}, {7}, {} };
        for (int[] t : tests) {
            int[] r = insertionSort(t);
            System.out.println(Arrays.toString(t)
                + " comparisons=" + r[0] + " shifts=" + r[1]);
        }
    }
}


//P2 : 
//Dry run for array : {4, 3, 2, 1}
//Pass   	j   key  a[j] 	a[j] vs key     	Action	         State after step
// 1        0    3     4     a[j] > key     shift a[0] to a[1]     [4,4,2,1]
// 1        -1   3     -     loop end        key at a[0]           [3,4,2,1]
// 2        1    2     4     a[j] > key     shift a[1] to a[2]     [3,4,4,1]
// 2        0    2     3     a[j] > key     shift a[0] to a[1]     [3,3,4,1]
// 2        -1   2     -     loop end        key at a[0]           [2,3,4,1]
// 3        2    1     4     a[j] > key     shift a[2] to a[3]     [2,3,4,4]
// 3        1    1     3    a[j] > key     shift a[1] to a[2]      [2,3,3,4]
// 3        0    1     2     a[j] > key     shift a[0] to a[1]     [2,2,3,4]
// 1        -1   1     -     loop end        key at a[0]           [1,2,3,4]


//Prediction(P1) : 
// {1, 2, 4, 5} comparisons = 6 shifts = 5
// {1, 2, 3, 4} comparisons = 3 shifts = 0
// {1, 2, 3, 4} comparisons = 6 shifts = 6
// {7} comparisons = 0 shifts = 0
// {}} comparisons = 0 shifts = 0 


//Output :
//[1, 2, 4, 5] comparisons=6 shifts=5
// [1, 2, 3, 4] comparisons=3 shifts=0
// [1, 2, 3, 4] comparisons=6 shifts=6
// [7] comparisons=0 shifts=0
// [] comparisons=0 shifts=0

//P3 : Insertion Sort is O(n) because it needs only one comparison per element
//  in an already sorted array, whereas Selection Sort is O(n^2) because it always 
//  searches the remaining array for the minimum element, even if it is already sorted.

//P4 : Total shifts = total inversions = 5
 
//P5 : Time complexity : O(n) (Best case) when array is sorted or nearly sorted so every elemnt compare once only
//                       O(n^2) (Worst case) array in desc order so every elemnt check many time so time complexity nearly O(n^2)
//     Space complexity : O(1) No extra memory use 

//P6 : Using >= instead of > makes Insertion Sort unstable because it can change the original order of equal elements.
//     Array after using >= {3,4b,4a} and using > array {3,4a,4b}
