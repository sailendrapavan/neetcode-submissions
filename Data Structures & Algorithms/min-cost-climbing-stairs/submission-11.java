class Solution {
    int minCost = Integer.MAX_VALUE;
    public int minCostClimbingStairs(int[] cost) {
        int dp[]  = new int[cost.length+1];
        Arrays.fill(dp,-1);
        return Math.min(minCost123(cost, 0 , cost.length, dp),minCost123(cost, 1 , cost.length, dp));
    }

   

 public int minCost123(int[] cost, int index, int n, int[] ar){
        if(index>n){
            return Integer.MAX_VALUE;
        }
        if(index==n){
            return 0;
        }
        if(ar[index]!=-1){
           return ar[index];
        }
        int oneStep =  minCost123(cost, index+1,n,ar);
        int twoSteps = minCost123(cost, index+2,n,ar);
        if(oneStep==Integer.MAX_VALUE && twoSteps==Integer.MAX_VALUE ){
            return Integer.MAX_VALUE;
        }

        return ar[index]= cost[index] + Math.min(oneStep,twoSteps);
    }

    public int recursive(int[] cost, int index, int dp[]){
        if(index==cost.length){
           return 0;
        }
        if(index > cost.length){
            return -1;
        }
        if(index == cost.length-1){
            return cost[index];
        }
        if(dp[index]!=-2){
            return dp[index];
        }
        int oneStep =  recursive(cost,index+1,dp);
        int secondStep = recursive(cost,index+2,dp);
        if(oneStep==-1 && secondStep==-1){
            return dp[index] = Integer.MAX_VALUE;
        }
        if(oneStep==-1){
            return dp[index] = secondStep + cost[index];
        } else if (secondStep == -1){
            return dp[index] = oneStep + cost[index];
        }
        dp[index] = Math.min(oneStep, secondStep) + cost[index];
        return dp[index];
    }


}
