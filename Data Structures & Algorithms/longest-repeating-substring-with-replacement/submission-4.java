class Solution {

    public int characterReplacement(String s, int k) {
        if(s.length() <2){
            return s.length();
        }
      return slidingwindow(s,k);
    }

    public int slidingwindow(String str, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int l = 0, r = 0;
        int maxLen = 0;
        int maxFrequency = 0;
        while (r < str.length()) {
            map.put(str.charAt(r), map.getOrDefault(str.charAt(r), 0)+1);
            maxFrequency = Math.max(maxFrequency,map.get(str.charAt(r)));
            while((r-l+1) -maxFrequency>k){
                map.put(str.charAt(l), map.get(str.charAt(l)) - 1);
                l++;
                maxFrequency = Collections.max(map.values());
            }
            maxLen= Math.max(maxLen, r-l+1);
            r++;
        }
        return maxLen;    
    }

}
