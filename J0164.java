
// P1 : Approch  
// The main goal is to find the number which is small or equal to target so for that first 
// we apply binary search with condition like and mid = low + (high - low) / 2; if(nums[mid] >= target) 
// { ans = mid; high = mid -1; } else {low = mid +1;} and at the end we return answer 

public class J0164 {
    public static int searchInsert(int[] nums,int target){
        int ans = nums.length;
        int left = 0;
        int right = nums.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2 ;

            if(nums[mid] >= target){
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans ;
    }
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 6};

        System.out.println("P1: " + searchInsert(nums, 5));   // expected 2
        System.out.println("P2: " + searchInsert(nums, 2));   // expected 1
        System.out.println("P3: " + searchInsert(nums, 7));   // expected 4
        System.out.println("P4: " + searchInsert(nums, 0));   // expected 0
        System.out.println("P5: " + searchInsert(new int[]{4}, 4));  // expected 0
        System.out.println("P6: " + searchInsert(new int[]{4}, 9));  // expected 1

        //P4 : target smaller than all, larger than all
        System.out.println("Edge case : " + searchInsert(new int[]{1,2,3,4,5,6}, 7)); // expected 6

    }
}
//Output : 
// P1: 2
// P2: 1
// P3: 4
// P4: 0
// P5: 0
// P6: 1

//P3:
//Time complexity : O(log n) every time array halves
//Space complexity : O(n) No extra memory used

//P4 :
//Edge case : 6 cause in line 6 I initiallze ans with nums.length if target doest satisfy the >= condition then it is the largest
// element so it should be in the last 