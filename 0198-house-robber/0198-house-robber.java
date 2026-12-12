class Solution {
    static int[] dp;
    static int solve(int[] nums,int i,int n){
        if(i>=n) return 0;
        if(dp[i]!=-1) return dp[i];
        int st=nums[i]+solve(nums,i+2,n);
        int sk=solve(nums,i+1,n);
        return dp[i]=Math.max(st,sk);

    }
    public int rob(int[] nums) {
        int n=nums.length;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(nums,0,n);

    }
}