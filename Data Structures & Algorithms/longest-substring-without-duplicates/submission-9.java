class Solution {
    public int lengthOfLongestSubstring1(String s) {
        int l = 0;
        int r = 0;
        //Cannot handle duplicates, so add new elements only after the window is valid
        HashSet<Character> set = new HashSet<>();
        int max = Integer.MIN_VALUE;
        if(s.length()==0){
            return 0;
        }

        while(r<s.length()){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
            max = Math.max(r-l+1,max);
            r++;
        }
        return max;
    }

    public int lengthOfLongestSubstring(String s){
        HashSet<Character> set = new HashSet<Character>();
        int i =0;
        int j = 0;
        int length = 0;
        while(j<s.length()){
            if(set.contains(s.charAt(j))){
                set.remove(s.charAt(i));
                i++;
            }else{
                length = Math.max(length, j-i+1);
                set.add(s.charAt(j));
                j++;
            }
        }
        return length;
    }
}
