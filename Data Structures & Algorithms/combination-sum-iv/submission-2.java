class Solution {
    public int combinationSum4(int[] nums, int target) {
        int dp[][] = new int [nums.length][target+1];
        for(int d[] : dp){
            Arrays.fill(d,-1);
        }
        return posi(nums, 0, target, dp);
    }


    int posi(int[] nums, int index, int target, int[][]dp){
        if(target==0){
            return 1;
        }
        if(target<0 || index>=nums.length){
            return 0;
        }
        if(dp[index][target]!=-1){
            return dp[index][target];
        }
        int count = 0 ;
        for(int i = 0;i<nums.length;i++){
            count = count + posi(nums, index, target - nums[i],dp);
        }
        return dp[index][target]= count;
    }
}