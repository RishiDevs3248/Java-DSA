public class CoinChange {

    // Tabulation
    public static int kanpsackDpTabulation(int coins[], int W) {
        int n = coins.length;
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = 1;
        }   
        for (int j = 0; j < dp[0].length; j++) {
            dp[0][j] = 0;
        }

        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j < W+1; j++) {
                int w = coins[i-1];
                if(w <= j){
                    int incProfit = dp[i][j-w];
                    int excProfit = dp[i-1][j];

                    dp[i][j] = incProfit + excProfit;
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        return  dp[n][W];
    }

    public static void main(String[] args) {
        int coins[] = {2,3,5,6};
        int sum = 10;
        int n = coins.length;
        int[][] dp = new int[n+1][sum+1];
        
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        // Tabulation
        System.out.println(kanpsackDpTabulation(coins, sum));
    }
    
}
