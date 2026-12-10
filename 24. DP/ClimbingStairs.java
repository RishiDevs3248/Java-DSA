public class ClimbingStairs {
    // fibonacci code

    public static int recFib(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return recFib(n - 1) + recFib(n - 2);
    }

    

    public static void main(String[] args) {
        // recurssion
        System.out.println(recFib(5));

    }

}
