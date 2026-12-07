public class CoinChange {
    public static int changeCoin(int coins[],int sum){
    int n=coins.length;
    int dp[][]=new int[n+1][sum+1];

    for(int i=0;i<n+1;i++){
        dp[i][0]=1;
    }

    for(int i=1;i<n+1;i++){
       for(int j=0;j<sum+1;j++){
           int v=coins[i-1];
           if(v<=j){
            //include
             int pick=dp[i][j-v];

             //not include
             int notPick=dp[i-1][j];
             dp[i][j]=pick+notPick;
           }else{
            dp[i][j]=dp[i-1][j];
           }
       }
    }
    return dp[n][sum];  
    }
    public static void main(String args[]){
    int coins[]={1,2,3};
    int sum=4;
    System.out.println(changeCoin(coins,sum));
    }
}
