class MaximumSumNAE {
    public static int maxSum(int arr[]){
            int max=Integer.MIN_VALUE;
            int n=arr.length;
            if (n == 0) return 0;
            if (n == 1) return arr[0];
            int dp[]=new int[n];
            dp[0]=arr[0];
            for(int i=1;i<n;i++){
                            
                // Pick current element
                int pick=arr[i];

                if(i>1){
                    pick=pick+dp[i-2];
                }

                //Not Pick Current element
                int notPick=dp[i-1];

                //Store elemnt
                dp[i]=Math.max(pick,notPick);
            }
        return dp[n-1];
    }
    public static void main(String args[]){
    int arr[]={4, 2, 7, 1, 8};
    System.out.println(maxSum(arr));
    }
}
