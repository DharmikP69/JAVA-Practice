import java.util.Arrays;

public class J0173 {

    static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (i >= 0 && j >= 0) {

            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }

            k--;
        }

        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }


    static void run(String label, int[] nums1, int m, int[] nums2, int n) {
        merge(nums1, m, nums2, n);
        System.out.println(label + ": " + Arrays.toString(nums1));
    }

    public static void main(String[] args) {
        run("P1", new int[]{1, 2, 3, 0, 0, 0}, 3, new int[]{2, 5, 6}, 3);   // expected [1, 2, 2, 3, 5, 6]
        run("P2", new int[]{1}, 1, new int[]{}, 0);                          // expected [1]
        run("P3", new int[]{0}, 0, new int[]{1}, 1);                         // expected [1]
        run("P4", new int[]{4, 5, 6, 0, 0, 0}, 3, new int[]{1, 2, 3}, 3);   // expected [1, 2, 3, 4, 5, 6]
        run("P5", new int[]{1, 2, 3, 0, 0, 0}, 3, new int[]{4, 5, 6}, 3);   // expected [1, 2, 3, 4, 5, 6]
        run("P6", new int[]{2, 0}, 1, new int[]{1}, 1);                      // expected [1, 2]
        run("P7", new int[]{-1, 0, 0, 3, 3, 3, 0, 0, 0}, 6, new int[]{1, 2, 2}, 3);  // expected [-1, 0, 0, 1, 2, 2, 3, 3, 3]
    }
}

//Output : 
// P1: [1, 2, 2, 3, 5, 6]
// P2: [1]
// P3: [1]
// P4: [1, 2, 3, 4, 5, 6]
// P5: [1, 2, 3, 4, 5, 6]
// P6: [1, 2]
// P7: [-1, 0, 0, 1, 2, 2, 3, 3, 3]