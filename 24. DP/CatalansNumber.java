public class CatalansNumber {

    public static int CN (int n, int dp[]){
        if(dp[n] != -1){
            return dp[n];
        }

        if( n == 0 || n == 1 ){
            return 1;
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (dp[i] == -1) {
                dp[i] = CN(i, dp);
            }
            
            if (dp[n - i - 1] == -1) {
                dp[n - i - 1] = CN(n - i - 1, dp);
            }

            ans += dp[i] * dp[n - i - 1];
        }

        if(dp[n] == -1){
            dp[n] = ans;
        }

        return ans;
    }

    public static void main(String[] args) {
        int n = 4;
        int dp[] = new int[n+1];
        for (int i = 0; i <= n; i++) {
            dp[i] = -1;
        }
        System.out.println(CN(n, dp));
    }
    
}
