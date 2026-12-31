class Solution {
    public int maxProduct1233(int[] nums) {
        int prefixSum = 1;
        int suffixSum = 1;
        int max = Integer.MIN_VALUE;
        for(int i =0;i<nums.length;i++){
            if(prefixSum==0){
                prefixSum = 1;
            }
            if(suffixSum==0){
                suffixSum = 1;
            }
            prefixSum= prefixSum * nums[i];
            suffixSum = suffixSum * nums[nums.length-i-1];
            max = Math.max(max,Math.max(prefixSum,suffixSum));
        }
        return max;
    }


    public int maxProduct1234(int[] nums){
        //outofmemeory
        int[][] dp = new int[nums.length][nums.length];
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        for(int i =0;i<nums.length;i++){
           for(int j =i;j<nums.length;j++){
              if(i==j){
                dp[i][j] = nums[i];
              }else{
                dp[i][j] = dp[i][j-1] * nums[j];
              }
              max = Math.max(dp[i][j],max);
           }
        }
        return max;
    }


    //kadens
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int curMin = 1, curMax = 1;

        for (int num : nums) {
            int tmp = curMax * num;
            curMax = Math.max(Math.max(num * curMax, num * curMin), num);
            curMin = Math.min(Math.min(tmp, num * curMin), num);
            res = Math.max(res, curMax);
        }
        return res;
    }
   
}
