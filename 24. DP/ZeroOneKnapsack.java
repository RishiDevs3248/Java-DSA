public class ZeroOneKnapsack {

    public static int kanpsack(int val[], int wt[], int W, int n){
        if(W == 0 || n == 0){
            return 0;
        } 

        if(wt[n-1] < W){
            // include
            int ans1 = val[n-1] + kanpsack(val, wt, W-wt[n-1], n-1);

            // exclude
            int ans2 = kanpsack(val, wt, W, n - 1);

            return Math.max(ans1, ans2);
        }else{
            return kanpsack(val, wt, W, n - 1);
        }
    }

    public static void main(String[] args) {
        int val[] = {15, 14 ,10 ,45 ,30};
        int wt[] = {2, 5, 1, 3, 4};
        int W = 7;
        int n = 5;

        System.out.println(kanpsack(val, wt, W, n));
    }
    
}
