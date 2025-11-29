public class Main {
    public static void main(String[] args) {
        System.out.println(climbStairs(2));
        System.out.println(climbStairs(3));
        System.out.println(climbStairs(4));
    }

    public static int climbStairs(int n) {
        // casos base
        if (n == 0 || n == 1) {
            return 1;
        }

        // recursão
        return climbStairs(n - 1) + climbStairs(n - 2);
    }
}
