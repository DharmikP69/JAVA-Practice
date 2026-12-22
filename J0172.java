//Approch: two variable z to counting 0 and o for counting 1 and nums.length - (o + z) = number of two, Then with three loop 
//         put the number of z and o and rest two in array.
import java.util.Arrays;

public class J0172 {

    static void sortColors(int[] nums) {
        int z = 0;
        int o = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0)
                z++;
            else if (nums[i] == 1)
                o++;
        }

        for (int i = 0; i < z; i++) {
            nums[i] = 0;
        }

        for (int i = z; i < z + o; i++) {
            nums[i] = 1;
        }

        for (int i = z + o; i < nums.length; i++) {
            nums[i] = 2;
        }
    }

    static void run(String label, int[] nums) {
        sortColors(nums);
        System.out.println(label + ": " + Arrays.toString(nums));
    }

    public static void main(String[] args) {
        run("P1", new int[]{2, 0, 2, 1, 1, 0});   // expected [0, 0, 1, 1, 2, 2]
        run("P2", new int[]{2, 0, 1});             // expected [0, 1, 2]
        run("P3", new int[]{0});                   // expected [0]
        run("P4", new int[]{1, 1, 1});             // expected [1, 1, 1]
        run("P5", new int[]{2, 2, 0, 0});          // expected [0, 0, 2, 2]
        run("P6", new int[]{1, 0});                // expected [0, 1]
        run("P7", new int[]{});                   // expected []
        run("E1", new int[]{2,0,0,0,2,2,0});
        run("E2", new int[]{2,2,2,1,1,1,0,0,0});
        run("E3", new int[]{0,0,0,0,0,0});
    }
}
//Output : 
// P1: [0, 0, 1, 1, 2, 2]
// P2: [0, 1, 2]
// P3: [0]
// P4: [1, 1, 1]
// P5: [0, 0, 2, 2]
// P6: [0, 1]
// P7: []

//Time : O(n) One pass to coutn number of every element
//Space : O(1) Only two variuable used and final answer is return in the same array

//Test case :
// E1: [0, 0, 0, 0, 2, 2, 2]
// E2: [0, 0, 0, 1, 1, 1, 2, 2, 2]
// E3: [0, 0, 0, 0, 0, 0]