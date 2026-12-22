//Approch : 
// First is to find the sorted half from mid and then finding that target should be lie inside end to mid.
// Like after mid if the left part of array is sorted then we have to check that if target lies between low and mid 
// if not then try in other part. Same for the right part
public class J0166 {

    static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right){
            int mid = (left + right ) / 2;

            if(nums[mid] == target) return mid;

            if(nums[left] <=nums[mid]){
                if(nums[left] <= target && target <= nums[mid]){
                    right = mid -1;
                } else {
                    left = mid +1;
                }
            } else {
                if(nums[mid] <= target && target <= nums[right]){
                    left = mid+1; 
                } else {
                    right = mid-1;
                }
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};

        System.out.println("P1: " + search(nums, 0));   // expected 4
        System.out.println("P2: " + search(nums, 3));   // expected -1
        System.out.println("P3: " + search(new int[]{1}, 0));   // expected -1
        System.out.println("P4: " + search(new int[]{1}, 1));   // expected 0
        System.out.println("P5: " + search(nums, 4));   // expected 0
        System.out.println("P6: " + search(nums, 2));   // expected 6
        System.out.println("P7: " + search(new int[]{3, 1}, 1));  // expected 1

        //Edge case
        System.out.println("E1: " + search(new int[]{2,3,4,5,1}, 5));  // expected 3
        System.out.println("E2: " + search(new int[]{4,5,6,1,2,3}, 1));  // expected 3
    }
}

// P3 : Output : 
// P1: 4
// P2: -1
// P3: -1
// P4: 0
// P5: 0
// P6: 6
// P7: 1

//Time complexity : O(log n)
//Space complexity : O(1)

//E1: 3
//E2: 3