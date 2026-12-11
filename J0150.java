public class J0150 {

    static int divide(int a, int b) {
        return a / b;
    }

    static String getNull() {
        return null;
    }

    static String test1() {
        try {
            System.out.println("A");
            divide(10, 0);
            System.out.println("B");
            return "try";
        } catch (ArithmeticException e) {
            System.out.println("C");
            return "catch";
        } finally {
            System.out.println("D");
        }
    }

    static int test2() {
        try {
            return 1;
        } finally {
            System.out.println("F");
        }
    }

    static void test3() {
        try {
            String s = getNull();
            System.out.println(s.length());
        } catch (ArithmeticException e) {
            System.out.println("Arith");
        } catch (NullPointerException e) {
            System.out.println("NPE");
        } finally {
            System.out.println("done3");
        }
    }

    static void test4() throws Exception {
        throw new Exception("checked");
    }

    public static void main(String[] args) {
        System.out.println(test1());
        System.out.println(test2());
        test3();

        try {
            int[] arr = new int[3];
            arr[arr.length] = 5;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(Integer.parseInt("abc"));
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }

        try {
            test4();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
//Output :
// A
// C
// D
// catch
// F
// 1
// NPE
// done3
// Index 3 out of bounds for length 3
// For input string: "abc"
// checked