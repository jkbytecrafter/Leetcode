class Solution {
    static int n;
    static int k;
    static long[]prefNums;
    static long []prefCost;
    static long[]dp;
    public long minimumCost(int[] nums, int[] cost, int k) {
        this.n=nums.length;
        this.k=k;
        prefNums=new long[n+1];
        prefCost=new long[n+1];
        for(int i=0;i<n;i++){
            prefNums[i+1]=prefNums[i]+nums[i];
            prefCost[i+1]=prefCost[i]+cost[i];
        }
        dp=new long[n+1];
        Arrays.fill(dp,-1);
        return solve(0);
    }
    public long solve(int i){
        if(i==n){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        long ans=Long.MAX_VALUE;
        long penalty=(long)k*(prefCost[n]-prefCost[i]);
        for(int j=i;j<n;j++){
            long curr=prefNums[j+1]*(prefCost[j+1]-prefCost[i]);
            long total=curr+penalty+solve(j+1);
            ans=Math.min(ans,total);
        }
        dp[i]=ans;
        return ans;
    
    }
}