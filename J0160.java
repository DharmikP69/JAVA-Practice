import java.util.Arrays;

public class J0160 {

    static int comparisons = 0;

    static void mergeSort(int[] a, int left, int right) {
        if (left >= right)
            return;
        int mid = left + (right - left) / 2;
        mergeSort(a, left, mid);
        mergeSort(a, mid + 1, right);
        merge(a, left, mid, right);
    }

    static void merge(int[] a, int left, int mid, int right) {
        int[] L = Arrays.copyOfRange(a, left, mid + 1);
        int[] R = Arrays.copyOfRange(a, mid + 1, right + 1);
        int i = 0, j = 0, k = left;
        while (i < L.length && j < R.length) {
            comparisons++;
            if (L[i] <= R[j]) {
                a[k++] = L[i++];
            } else {
                a[k++] = R[j++];
            }
        }
        while (i < L.length)
            a[k++] = L[i++];
        while (j < R.length)
            a[k++] = R[j++];
    }

    public static void main(String[] args) {
        int[][] tests = { { 38, 27, 43, 3 }, { 1, 2, 3, 4 }, { 4, 3, 2, 1 }, { 7 }, {} };
        for (int[] t : tests) {
            comparisons = 0;
            mergeSort(t, 0, t.length - 1);
            System.out.println(Arrays.toString(t) + " comparisons=" + comparisons);
        }
    }
}

//Output : 
//[3, 27, 38, 43] comparisons=5
// [1, 2, 3, 4] comparisons=4
// [1, 2, 3, 4] comparisons=4
// [7] comparisons=0
// [] comparisons=0

//P3 : In the both array there are total 4 comparisons made in both caseand yes merge sort's best time complexity is O(n log n)

//P4 :              n = 8              level 1
//                   /\
//                  /  \
//                n=4    n=4           level 2
//                /\      /\
//               /  \    /  \ 
//              n=2 n=2 n=2 n=2        level 3
//              /\   /\  /\  /\
//              1 1 1  1 1 1 1 1       level 4
// There are total 3 levels and each level just solve (n / 2^ level) work. 
// So for every level the work is halved so time complexity is O(n Log n)

// P5 : Merge Sort requires an extra array to store the elements while merging two sorted halves.


//P6 : Merge Sort is stable because it maintains the relative order of equal elements. Using <= in the merge condition ensures 
// that the left element is selected first when both elements are equal. Using < may change their relative order, 
// making the algorithm unstable.