//Approch : Approach: Divide the array recursively into two halves until each subarray contains a single element. 
// Then merge the subarrays by comparing elements and placing them in sorted order until the entire array is sorted.
import java.util.Arrays;

public class J0174 {

    static void mergeSort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;

        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);

        merge(arr, low, mid, high);
    }

    @SuppressWarnings("ManualArrayToCollectionCopy")
    static void merge(int[] arr, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {

            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= high) {
            temp[k++] = arr[j++];
        }

        for (int x = 0; x < temp.length; x++) {
            arr[low + x] = temp[x];
        }
    }

    static void run(String label, int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
        System.out.println(label + ": " + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        run("P1", new int[]{38, 27, 43, 3, 9, 82, 10});
        run("P2", new int[]{5, 2, 3, 1});
        run("P3", new int[]{1});
        run("P4", new int[]{});
        run("P5", new int[]{2, 1});
        run("P6", new int[]{5, 5, 5});
        run("P7", new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1});
        run("P8", new int[]{-3, 5, -1, 0, 2});
        run("E1", new int[]{1,2,6,5,8,9,7,10});
        run("E2", new int[]{2,2,2,1,1,1,0,0,0});
        run("E3", new int[]{0,0,0,0,0,0});
    }
}
//Output : 
// P1: [3, 9, 10, 27, 38, 43, 82]
// P2: [1, 2, 3, 5]
// P3: [1]
// P4: []
// P5: [1, 2]
// P6: [5, 5, 5]
// P7: [1, 2, 3, 4, 5, 6, 7, 8, 9]
// P8: [-3, -1, 0, 2, 5]

//Time : O(n log n) 
//Space : O(n) for the temporary arrays used during merging.

//E1: [1, 2, 5, 6, 7, 8, 9, 10]
// E2: [0, 0, 0, 1, 1, 1, 2, 2, 2]
// E3: [0, 0, 0, 0, 0, 0]