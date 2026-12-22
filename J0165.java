//P1 : Approch : 
// First we by using start we find the first occurance of the element if it find then we continue searching in left direction
// to find smaller then that number and same for end we find last occurance and if we get then we continue to search in right
// direction and store the first and last.

import java.util.Arrays;

public class J0165 {
    public static int[] searchRange(int[] nums, int target) {
        int[] ans = { -1, -1 };
        int start = binarySearch(nums, target, true);
        int end = binarySearch(nums, target, false);

        ans[0] = start;
        ans[1] = end;
        return ans;
    }

    public static int binarySearch(int[] nums, int target, boolean findStartIndex) {
        int start = 0;
        int end = nums.length - 1;
        int ans = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                ans = mid;
                if (findStartIndex) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};

        System.out.println("P1: " + Arrays.toString(searchRange(nums, 8)));    // expected [3, 4]
        System.out.println("P2: " + Arrays.toString(searchRange(nums, 6)));    // expected [-1, -1]
        System.out.println("P3: " + Arrays.toString(searchRange(new int[]{}, 0)));  // expected [-1, -1]
        System.out.println("P4: " + Arrays.toString(searchRange(new int[]{2, 2, 2, 2}, 2)));  // expected [0, 3]
        System.out.println("P5: " + Arrays.toString(searchRange(new int[]{1}, 1)));  // expected [0, 0]
        System.out.println("P6: " + Arrays.toString(searchRange(nums, 10)));   // expected [5, 5]
    }
}
//P3 Output : 
// P1: [3, 4]
// P2: [-1, -1]
// P3: [-1, -1]
// P4: [0, 3]
// P5: [0, 0]
// P6: [5, 5]

//P4 :
//Time : O(log n) standard time for binary search
//Space : O(1) no extra memory used