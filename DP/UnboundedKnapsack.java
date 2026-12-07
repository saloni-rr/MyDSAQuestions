public class UnboundedKnapsack {
    public static int maxSum(int val[],int wt[], int C){
        int n=wt.length;
        //declare array
        int dp[][]=new int[n+1][C+1];
        //i=weight and j=Capacity
        for(int i=1;i<n+1;i++){
            for(int j=0;j<C+1;j++){
                if(wt[i-1]<=j){
                    //include
                  int pick=val[i-1]+dp[i-1][j-wt[i-1]];

                  //exclude
                  int notPick=dp[i-1][j];

                  dp[i][j]=Math.max(pick,notPick);
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
         return dp[n][C];
    }
    public static void main(String args[]){
    int val[]={12,10,20,15};
    int wt[]={2,1,3,2};
    int C=5;
        System.out.println(maxSum(val, wt, C));
    }
}
