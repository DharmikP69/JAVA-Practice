public class J0170 {

    static int mySqrt(int x) {
        int start = 1;
        int end = x;
        int ans = 0;
        while (start <= end){
            int mid = start + (end - start)/2 ;

            if((long)mid * mid == x){
                return mid;
            } else if (mid > x/mid){
                end = mid-1;
            } else {
                ans = mid;
                start = mid+1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        System.out.println("P1: " + mySqrt(4));            // expected 2
        System.out.println("P2: " + mySqrt(8));            // expected 2
        System.out.println("P3: " + mySqrt(0));            // expected 0
        System.out.println("P4: " + mySqrt(1));            // expected 1
        System.out.println("P5: " + mySqrt(2147395599));   // expected 46339
        System.out.println("P6: " + mySqrt(2147483647));   // expected 46340
        System.out.println("P7: " + mySqrt(15));           // expected 3
        System.out.println("P8: " + mySqrt(16));           // expected 4
    }
}
//Output : 
// P1: 2
// P2: 2
// P3: 0
// P4: 1
// P5: 46339
// P6: 46340
// P7: 3
// P8: 4

//Time: O(log n) every time search space halved
//Space: O(n) No extra memory used