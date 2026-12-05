public class TargetSumSubset {
    public static boolean isTargetSum(int arr[],int sum){
        int n=arr.length;
        boolean dp[][]=new boolean[n+1][sum+1];
        //bcoz empty set is also subset of any set and sum of emp
        for(int i=0;i<n+1;i++){
            dp[i][0]=true;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                if(arr[i-1]<=j){
                    //include
                    boolean pick=dp[i-1][j-arr[i-1]];

                    //exclude
                    boolean notPick=dp[i-1][j];
                    
                    dp[i][j]=pick||notPick;
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
    public static void main(String args[]){
        int arr[]={1,2,3,4};
        int sum=6;
        System.out.println(isTargetSum(arr, sum));
}
}