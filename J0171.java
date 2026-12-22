class J0171 {
    public static int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;

        // Find maximum pile
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int hours = 0;

            // Calculate total hours required
            for (int pile : piles) {
                hours += (pile + mid - 1) / mid;
            }

            if (hours <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        System.out.println("P1: " + minEatingSpeed(new int[]{3, 6, 7, 11}, 8));          // expected 4
        System.out.println("P2: " + minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5));    // expected 30
        System.out.println("P3: " + minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6));    // expected 23
        System.out.println("P4: " + minEatingSpeed(new int[]{1}, 1));                     // expected 1
        System.out.println("P5: " + minEatingSpeed(new int[]{5, 5, 5}, 3));               // expected 5
        System.out.println("P6: " + minEatingSpeed(new int[]{1, 1, 1, 1}, 4));            // expected 1
        System.out.println("P7: " + minEatingSpeed(new int[]{312884470}, 312884469));    // expected 2
    }
}
//Output : 
// P1: 4
// P2: 30
// P3: 23
// P4: 1
// P5: 5
// P6: 1
// P7: 2