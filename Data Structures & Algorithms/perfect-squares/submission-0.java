class Solution {
    public int numSquares(int n) {
        return targetSum(n,1,new Integer[n + 1][(int) Math.sqrt(n) + 1]);
    }



    public int targetSum(int target, int number,Integer [][] dp ){
        if(target==0){
            return 0;
        }

        if(target<0 || (number*number>target)){
            return -1;
        }
        if(dp[target][number]!=null){
            return dp[target][number];
        }

        int take = targetSum(target-(number*number), number,dp);
        int skip = targetSum(target, number+1,dp);

        if(take==-1 && skip==-1){
            return dp[target][number]= -1;
        }
        if(take == -1){
            return dp[target][number] =skip;
        }
        if(skip == -1){
            return dp[target][number] = 1+ take;
        }
        return dp[target][number]= Math.min(1+take,skip);
        
    }
}