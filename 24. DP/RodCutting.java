public class RodCutting {
    
    // Unbounded knapsack

    public static int rodLengthCal(int len[], int val[], int W){
        int n = val.length;

        int dp[][] = new int[n+1][W+1];

        for( int i =0 ; i < dp.length ; i++){
            dp[i][0] = 0;
        }
        
        for (int j = 0; j < dp[0].length; j++) {
            dp[0][j] = 0;
        }
        
        
        for( int i=1 ; i<dp.length; i++){
            for (int j = 1; j< dp[0].length; j++){
                if(len[i-1]<=j){
                    dp[i][j] = Math.max( val[i-1] + dp[i][j-len[i-1]],dp[i-1][j]);
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        
        
        return dp[n][W];
    }

    public static void main(String[] args) {
        int length[] = {1,2,3,4,5,6,7,8};
        int value[] = {1,5,8,9,10,17,17,20};
        int rodLength = 8;

        System.out.println(rodLengthCal(length, value, rodLength));
    }
}
