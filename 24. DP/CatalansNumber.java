public class CatalansNumber {

    // memo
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


    // Tab
    public static int CNTab (int n){
        int dp[] = new int[n + 1];
        dp[0] = dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            for(int j = 0; j < i; j++){
                dp[i] += dp[j] * dp[i-j-1];
            }
        }

        return dp[n];
    }


    /*
    * similar question (que solved by catalan no.)
    * 1. count BST
    * 2. Mountain Range
    */ 
    public static void main(String[] args) {
        int n = 4;
        int dp[] = new int[n+1];
        for (int i = 0; i <= n; i++) {
            dp[i] = -1;
        }
        System.out.println(CN(n, dp));
        System.out.println(CNTab(n));
    }
    
}
