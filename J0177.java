// Approach: Apply Quickselect by converting the kth largest element into its ascending sorted index
// using target = nums.length - k. After partitioning, the pivot reaches its correct sorted index p.
// If p == target, return the pivot. If p < target, search right; otherwise, search left.
public class J0177 {

    static int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        int low = 0, high = nums.length - 1;

        while (low <= high) {
            int p = partition(nums, low, high);

            if (p == target) return nums[p];
            else if (p < target) low = p + 1;
            else high = p - 1;
        }

        return -1;
    }

    static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (nums[j] <= pivot) {
                i++;

                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        int temp = nums[i + 1];
        nums[i + 1] = nums[high];
        nums[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        System.out.println("P1: " + findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
        System.out.println("P2: " + findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
        System.out.println("P3: " + findKthLargest(new int[]{1}, 1));
        System.out.println("P4: " + findKthLargest(new int[]{2, 1}, 1));
        System.out.println("P5: " + findKthLargest(new int[]{2, 1}, 2));
        System.out.println("P6: " + findKthLargest(new int[]{5, 5, 5, 5}, 2));
        System.out.println("P7: " + findKthLargest(new int[]{7, 6, 5, 4, 3, 2, 1}, 7));
        System.out.println("P8: " + findKthLargest(new int[]{-1, -1}, 2));
        System.out.println("P9: " + findKthLargest(new int[]{1, 2, 3, 4, 5, 6}, 3));

        System.out.println("E1: " + findKthLargest(new int[]{9, 4, 7, 1, 3}, 2));
        System.out.println("E2: " + findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 1));
        System.out.println("E3: " + findKthLargest(new int[]{-5, -2, -9, -1}, 3));
    }
}

// Trace Table for P1:
// Input: nums = [3, 2, 1, 5, 6, 4], k = 2
// Target index = nums.length - k = 6 - 2 = 4
//
// | low | high | pivot | p | Target Index | Decision             |
// |-----|------|-------|---|--------------|----------------------|
// | 0   | 5    | 4     | 3 | 4            | Search right (low=4) |
// | 4   | 5    | 5     | 4 | 4            | Found!               |
//
// After first partition:  [3, 2, 1, 4, 6, 5]
// After second partition: [3, 2, 1, 4, 5, 6]
//
// Output:
// P1: 5
// P2: 4
// P3: 1
// P4: 2
// P5: 1
// P6: 5
// P7: 1
// P8: -1
// P9: 4

// Time Complexity:
// Average: O(n) - Each partition reduces the search space, giving approximately n + n/2 + n/4 + ... = O(n).
// Worst: O(n^2) - Repeatedly unbalanced partitions reduce the search space by only one element.
// P9 triggers the worst case because the last-element pivot is repeatedly the largest element.

// Space Complexity:
// O(1) - Iterative Quickselect uses only a constant number of variables and modifies the input array.

// E1: 7
// E2: 6
// E3: -5