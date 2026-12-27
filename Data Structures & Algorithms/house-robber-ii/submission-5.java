class Solution {
    public int rob(int[] nums) {
       int n=nums.length;
       if(n==1) return nums[0];
       return Math.max(find(nums,0,n-2),find(nums,1,n-1));
    }
    public int find(int[]nums,int s,int e)
    {
        int n=e-s+1;
        if(n==1)return nums[s];
        int[]dp=new int[n+1];
        dp[0]=nums[s];
        dp[1]=Math.max(nums[s],nums[s+1]);
        for(int i=2;i<=n-1;i++)
        {
            dp[i]=Math.max(dp[i-1],(dp[i-2]+nums[s+i]));
        }
        return dp[n-1];
    }
}
