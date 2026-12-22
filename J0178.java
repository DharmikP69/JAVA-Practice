// Approach:
// Apply Binary Search on the Answer. The minimum possible largest subarray sum is max(nums),
// because every element must belong to a subarray. The maximum is sum(nums), because the
// entire array can form one subarray. For each mid, greedily create continuous subarrays
// without allowing their sum to exceed mid. If required subarrays <= k, mid is feasible;
// otherwise, it is not feasible. If feasible, search left; otherwise, search right.
public class J0178 {

    static int splitArray(int[] nums, int k) {
        int low = 0, high = 0;

        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (canSplit(nums, k, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    static boolean canSplit(int[] nums, int k, int mid) {
        int count = 1;
        int sum = 0;

        for (int num : nums) {
            if (sum + num > mid) {
                count++;
                sum = num;
            } else {
                sum += num;
            }
        }

        return count <= k;
    }

    public static void main(String[] args) {

        System.out.println("P1: " + splitArray(new int[]{7, 2, 5, 10, 8}, 2));
        System.out.println("P2: " + splitArray(new int[]{1, 2, 3, 4, 5}, 2));
        System.out.println("P3: " + splitArray(new int[]{1, 4, 4}, 3));
        System.out.println("P4: " + splitArray(new int[]{10}, 1));
        System.out.println("P5: " + splitArray(new int[]{1, 1, 1, 1}, 4));
        System.out.println("P6: " + splitArray(new int[]{1, 1, 1, 1}, 1));
        System.out.println("P7: " + splitArray(new int[]{2, 3, 1, 2, 4, 3}, 5));
        System.out.println("P8: " + splitArray(new int[]{1, 2, 3, 4, 5}, 1));
        System.out.println("P9: " + splitArray(new int[]{1, 2, 3, 4, 5}, 5));

        System.out.println("E1: " + splitArray(new int[]{1, 2, 3, 4, 5}, 3));
        System.out.println("E2: " + splitArray(new int[]{5, 5, 5, 5, 5}, 2));
        System.out.println("E3: " + splitArray(new int[]{0, 0, 0}, 2));
    }
}

// Trace Table for P1:
//
// Input: nums = [7, 2, 5, 10, 8], k = 2
// low = max(nums) = 10
// high = sum(nums) = 32
//
// | low | high | mid | Subarrays Needed | Feasible | Next Range |
// |-----|------|-----|------------------|----------|------------|
// | 10  | 32   | 21  | 2                | true     | 10 - 21   |
// | 10  | 21   | 15  | 3                | false    | 16 - 21   |
// | 16  | 21   | 18  | 2                | true     | 16 - 18   |
// | 16  | 18   | 17  | 3                | false    | 18 - 18   |
//
// Final Answer = 18
//
// Explanation of feasibility checks:
//
// mid = 21:
// [7, 2, 5] = 14
// [10, 8] = 18
// Required subarrays = 2 -> feasible.
//
// mid = 15:
// [7, 2, 5] = 14
// [10] = 10
// [8] = 8
// Required subarrays = 3 -> not feasible.
//
// mid = 18:
// [7, 2, 5] = 14
// [10, 8] = 18
// Required subarrays = 2 -> feasible.
//
// mid = 17:
// [7, 2, 5] = 14
// [10] = 10
// [8] = 8
// Required subarrays = 3 -> not feasible.
//
// Output:
// P1: 18
// P2: 9
// P3: 4
// P4: 10
// P5: 1
// P6: 4
// P7: 4
// P8: 15
// P9: 5

// Time Complexity:
// O(n * log(sum - max + 1))
// n = number of array elements. Each feasibility check scans the array once: O(n).
// Binary Search performs O(log(sum - max + 1)) checks, where sum is the total array sum
// and max is the largest element.
// Space Complexity:
// O(1) - Only a constant number of variables are used; no extra array is created.


// E1: 6
// E2: 15
// E3: 0