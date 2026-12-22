//Approch : FInd the sorted half and store it's first element and then do it this while low <= high and return ans 
public class J0167 {

    static int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int ans = Integer.MAX_VALUE;

        while(low <= high){
            int mid = ( low + high ) / 2;

            if(nums[low] <= nums[mid]){
                ans = Math.min(ans,nums[low]);
                low = mid + 1;
            } else {
                ans = Math.min(ans,nums[mid]);
                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        System.out.println("P1: " + findMin(new int[]{3, 4, 5, 1, 2}));        // expected 1
        System.out.println("P2: " + findMin(new int[]{4, 5, 6, 7, 0, 1, 2}));  // expected 0
        System.out.println("P3: " + findMin(new int[]{11, 13, 15, 17}));       // expected 11
        System.out.println("P4: " + findMin(new int[]{1}));                     // expected 1
        System.out.println("P5: " + findMin(new int[]{2, 1}));                  // expected 1
        System.out.println("P6: " + findMin(new int[]{5, 1, 2, 3, 4}));         // expected 1
    }
}

//Output : 
// P1: 1
// P2: 0
// P3: 11
// P4: 1
// P5: 1
// P6: 1

//Time complexity : O(n) Standard Binary search time complexity in worst case
//Space complexity : O(1) No extra memory used