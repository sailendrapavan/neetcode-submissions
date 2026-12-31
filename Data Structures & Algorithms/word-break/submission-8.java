class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int dp[] = new int[s.length()];
        Arrays.fill(dp,-1);
        return recur(s,wordDict,0,dp);
    }

    //This will not work similar to coin change.. as in con chanh
    // 1 1 1 5 is same as 1 5 1 1 1 
    //But words gets changed and we are not coming back and trying from first again
    //Below problem will not work
    public boolean recur123(String s, List<String> list, int index, int elementIndex){
        if(index == s.length()){
            return true;
        }
        boolean take = false;
        boolean skip = false;
        if(elementIndex<list.size()){
            String curString = list.get(elementIndex);
            System.out.println(curString);
            System.out.println(index);
            if(index + curString.length()<=s.length() && s.substring(index, index+ curString.length()).equals(curString)){
                System.out.println("took");
                take=recur123(s, list,index + curString.length(), elementIndex);
            }
            skip = recur123(s, list,index,elementIndex+1);
        }
        return take || skip;
    }



    public boolean recur(String s, List<String> list, int index,int dp[]){
        if(index==s.length()){
            return true;
        }
        if(dp[index]!=-1){
            if(dp[index]==0){
                return false;
            }
            return true;
        }
        for(String match: list){
            int len = match.length();
            if(index + len<=s.length()){
                String extracted = s.substring(index, index + len);
                if(match.equals(extracted) && recur(s,list, index + len,dp)){
                    dp[index] = 1;
                    return true;
                }
            }
        }
        dp[index] = 0;
        return false;
    }
}
