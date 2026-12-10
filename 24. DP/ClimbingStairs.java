public class ClimbingStairs {
    // fibonacci code

    public static int recFib(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return recFib(n - 1) + recFib(n - 2);
    }

    public static int parentDpMemoFib(int n) {
        int[] dp = new int[n+1];
        return DpMemoFib(n, dp);

    }

    public static int DpMemoFib(int n, int[] dp) {
        if (dp[n] != 0){
            return dp[n];
        }

        if (n == 0 || n == 1) {
            return 1;
        }

        dp[n] = DpMemoFib(n - 1, dp) + DpMemoFib(n - 2, dp);
        return dp[n];
     }

    public static void main(String[] args) {
        // recurssion
        System.out.println(recFib(5));

        // DP memoization
        System.out.println(parentDpMemoFib(5));

    }

}
