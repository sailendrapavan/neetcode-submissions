class Solution {

    public int climbStairs(int n) {
        int[] ar = new int[n+1]; 
        Arrays.fill(ar, -1);
        return climb3(0, n,ar);
    }


    public int climb3(int index, int n, int [] ar){
        if(index>n){
            return 0;
        }
        if(index == n) {
            return 1;
        }
        if(ar[index]!=-1){
            return ar[index];
        }
        return ar[index] = climb3(index+1,n, ar) + climb3(index+2,n,ar);
    }



    public int climb2(int index, int[] ar){
        if(index<0){
            return 0;
        }
        if(index==0){
            return 1;
        }
        if(ar[index]!=-1){
            return ar[index];
        }
        int oneStep = climb2(index-2,ar);
        int twoStep = climb2(index-1,ar);
        int result =  oneStep + twoStep;
        ar[index] = result;
        return result;
    }

    public int climb22(int n, int index, int[] ar){
        if(index == n){
            return 1;
        }
        if(index>=n){
            return 0;
        }
        if(ar[index]!=-1){
            return ar[index];
        }
        int twoStep = climb22(n, index+2, ar);
        int oneStep = climb22(n, index+1, ar);
    
        return ar[index] = twoStep+oneStep;
    }
}
