class Solution {
    boolean found = false;
    public boolean canPartition(int[] nums) {

         int sum = 0;
         for(int a: nums){
            sum = sum + a;
         }
         if(sum%2!=0){
             return false;
         }
        int targetSum = sum/2;
        Boolean dp[][] = new Boolean[nums.length+1][targetSum+1];

        
        return recr(nums,0, targetSum, dp);
    }

    public boolean recr(int nums[], int index,int targetSum, Boolean[][] dp){
      if(targetSum==0){
        return dp[index][targetSum] = true;
      }
      if(index==nums.length || targetSum<0){
        return dp[index][targetSum]= false;
      }

      if(dp[index][targetSum]!=null){
        return dp[index][targetSum];
      }
      boolean notTake =  recr(nums, index+1, targetSum,dp);
      boolean take = false;
      if(targetSum>=nums[index]){
         take = recr(nums, index+1, targetSum - nums[index],dp);
      }
      return dp[index][targetSum]  = take||notTake;  
    }


     // we cannot memorise this as state is very diferent at each stage
    public void recur(int nums[], int index, int leftSum, int rightSum){
       if(index==nums.length){
          if(!found && leftSum==rightSum){
            found = true;
          }
          return;
       }
       recur(nums, index+1, nums[index]+ leftSum, rightSum);
       recur(nums, index+1, leftSum, nums[index] + rightSum);
    }
}
