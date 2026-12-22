//Approch : Apply Binary Search by treating the 2D matrix as a sorted 1D array. Convert mid into row and column using
//  row = mid / n and col = mid % n, where n is the number of columns. Compare matrix[row][col] with the target and 
//  adjust low or high until the target is found or low > high.
public class J0176 {

    static boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int low = 0, high = m * n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int val = matrix[mid / n][mid % n];  

            if (val == target) return true;
            else if (val < target) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};

        System.out.println("P1: " + searchMatrix(mat, 3));                          // expected true
        System.out.println("P2: " + searchMatrix(mat, 13));                         // expected false
        System.out.println("P3: " + searchMatrix(mat, 60));                         // expected true
        System.out.println("P4: " + searchMatrix(mat, 1));                          // expected true
        System.out.println("P5: " + searchMatrix(mat, 61));                         // expected false
        System.out.println("P6: " + searchMatrix(mat, 0));                          // expected false
        System.out.println("P7: " + searchMatrix(new int[][]{{1}}, 1));             // expected true
        System.out.println("P8: " + searchMatrix(new int[][]{{1}}, 2));             // expected false
        System.out.println("P9: " + searchMatrix(new int[][]{{1, 3}}, 3));          // expected true
        System.out.println("P10: " + searchMatrix(new int[][]{{1}, {3}, {5}}, 3));  // expected true
        System.out.println("P11: " + searchMatrix(new int[][]{}, 5));               // expected false
        System.out.println("E1: " + searchMatrix(mat, 0));
        System.out.println("E2: " + searchMatrix(mat, 11));
        System.out.println("E3: " + searchMatrix(new int[][]{{1}, {3}, {5}}, 2));

    }
}
//Output :
// P1: true
// P2: false
// P3: true
// P4: true
// P5: false
// P6: false
// P7: true
// P8: false
// P9: true
// P10: true
// P11: Array out of bound exception

//Time	O(log(m*n))	Binary search halves the search space in every iteration.
//Space	(O(1)	Only a constant number of variables are used; no extra array is created.

//E1: false
// E2: true
// E3: false