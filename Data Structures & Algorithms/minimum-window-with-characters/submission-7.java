class Solution {
    public String minWindow13(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int minIndex = -1;
        for (int i = 0; i < t.length(); i++) {
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
        }
        int l = 0, r = 0;
        while (r < s.length()) {
            if(map.containsKey(s.charAt(r))){
                int frequency = map.get(s.charAt(r));
                if(frequency==1){
                    count++;
                }
                map.put(s.charAt(r), frequency-1);
            }

            while(count==map.size()){
                if(minLen>r-l+1){
                    minLen = r-l+1;
                    minIndex  = l;
                }
                if(map.containsKey(s.charAt(l))){
                    char c1 = s.charAt(l);
                    map.put(c1, map.get(c1) + 1);
                    if (map.get(c1) > 0) {
                        count--;
                    }
                }
              l++;
            }
            r++;
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minIndex, minIndex + minLen);
    }

    public String minWindow(String s, String t) {
        if(t.length()>s.length()){
            return "";
        }
        int minLen = Integer.MAX_VALUE;
        HashMap<Character, Integer> map = new HashMap<Character,Integer>();
        int count =0;
        int startIndex=0;
        for(int i=0;i<t.length();i++) {
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0)+1);
        }
        int l=0;
        int r=0;
        while(r<s.length()){
            if(map.containsKey(s.charAt(r))){
                int frequency = map.get(s.charAt(r));
                if(frequency==1){
                    count++;
                }
                map.put(s.charAt(r), frequency-1);
            }
            while(map.size()==count){
                if(minLen>r-l+1){
                    minLen = r-l+1;
                    startIndex = l;
                }                
                if(map.containsKey(s.charAt(l))) {
                   map.put(s.charAt(l), map.getOrDefault(s.charAt(l),0)+1);
                    if (map.get(s.charAt(l)) > 0) {
                        count--;
                    }
                }
                l++;
            }
            r++;
        }
        minLen = (minLen==Integer.MAX_VALUE?0:minLen);
        return s.substring(startIndex,startIndex+minLen);
    }
}