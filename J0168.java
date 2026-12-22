// Approach: Apply Binary Search by comparing nums[mid] with nums[mid + 1].If nums[mid] < nums[mid + 1], move right (start = mid + 1)
//  because a peak exists in the increasing direction. Otherwise, move left (end = mid).When start == end, return start as the peak
//  index. 
public class J0168 {
    static int findPeakElement(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        while(low < high){
            int mid = low + (high - low) / 2;

            if(nums[mid] < nums[mid + 1]){
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        System.out.println("P1: " + findPeakElement(new int[]{1, 2, 3, 1}));              // expected 2
        System.out.println("P2: " + findPeakElement(new int[]{1, 2, 1, 3, 5, 6, 4}));    // expected 1 or 5
        System.out.println("P3: " + findPeakElement(new int[]{5}));                       // expected 0
        System.out.println("P4: " + findPeakElement(new int[]{1, 2}));                    // expected 1
        System.out.println("P5: " + findPeakElement(new int[]{2, 1}));                    // expected 0
        System.out.println("P6: " + findPeakElement(new int[]{1, 2, 3, 4, 5}));           // expected 4
        System.out.println("P7: " + findPeakElement(new int[]{5, 4, 3, 2, 1}));           // expected 0
    }
}
//Output : 
// P1: 2
// P2: 5
// P3: 0
// P4: 1
// P5: 0
// P6: 4
// P7: 0

//Time complexity : O(log n) Every iteration array is halved 
//Space complexity : O(1) No extra memory used