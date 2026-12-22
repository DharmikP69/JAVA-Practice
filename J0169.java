public class J0169 {

    static int singleNonDuplicate(int[] nums) {
        
        int n = nums.length;
        if(n==1){return nums[0];}
        int low = 0;
        int high = nums.length - 1;

        if(nums[0] != nums[1]){ return nums[0];}
        if(nums[n-1] != nums[n-2]){ return nums[n-1];}
        while(low <= high){
            int mid = low + (high - low) /2;

            if(nums[mid] != nums[mid+1] && nums[mid] != nums[mid-1]){
                return nums[mid];
            }

            if(mid % 2 == 0 && nums[mid] == nums[mid+1] || mid % 2 != 0 && nums[mid] == nums[mid-1]){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("P1: " + singleNonDuplicate(new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8}));  // expected 2
        System.out.println("P2: " + singleNonDuplicate(new int[]{3, 3, 7, 7, 10, 11, 11}));     // expected 10
        System.out.println("P3: " + singleNonDuplicate(new int[]{5}));                            // expected 5
        System.out.println("P4: " + singleNonDuplicate(new int[]{1, 2, 2}));                      // expected 1
        System.out.println("P5: " + singleNonDuplicate(new int[]{1, 1, 2}));                      // expected 2
        System.out.println("P6: " + singleNonDuplicate(new int[]{1, 1, 2, 2, 3, 4, 4}));         // expected 3
    }
}
//Output : 
// P1: 2
// P2: 10
// P3: 5
// P4: 1
// P5: 2
// P6: 3

//Time: O(log n) every time search space halved
//Space: O(n) No extra memory used