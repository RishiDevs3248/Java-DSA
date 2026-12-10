public class ClimbingStairs {
    // fibonacci code

    public static int recFib(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return recFib(n - 1) + recFib(n - 2);
    }

    // DP memoization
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

    //  DP Tabulation
    public static int DpTabulationFib(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int i = 1; i < n; i++) {
            if(i-1 < 0 || i-2 < 0){
                dp[i] = dp[i - 1] + 0;
            }else{
                dp[i] = dp[i-1]+dp[i-2];   
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        // recurssion
        System.out.println(recFib(5));

        // DP memoization
        System.out.println(parentDpMemoFib(5));

        // DP Tabulation
        System.out.println(DpTabulationFib(4));

    }

}
