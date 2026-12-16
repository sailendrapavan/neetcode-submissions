class Solution {

    public boolean checkInclusion123(String s1, String s2) {
        int a[] = new int[26];
        int b[] = new int[26];
        if(s1.length()>s2.length()){
            return false;
        }
        for(int i =0;i<s1.length();i++){
            a[s1.charAt(i)-'a']++;
            b[s2.charAt(i)-'a']++;
        }
        int matches = 0;

        for(int i =0;i<26;i++){
            if(a[i]==b[i]){
               matches++;
            }
        }
        if(matches == 26){
            return true;
        }
        int l=0;
        for(int r = s1.length();r<s2.length();r++){
          if(matches==26){
            return true;
           }
           int indexIn =  s2.charAt(r)-'a';
           int indexOut = s2.charAt(l)-'a';
           b[indexIn]++;
           if(b[indexIn] == a[indexIn]){
                matches++;
           }else if(b[indexIn] == a[indexIn]+1){
             matches--;
           }
           b[indexOut]--;
            if(b[indexOut] == a[indexOut]){
                matches++;
           } else if(b[indexOut] == a[indexOut]-1){
               matches--;
           }
           l++;
        }
        return matches==26;
    }

    public boolean checkInclusion(String s1, String s2){
        int matches =0;    
        int a[] = new int[26];
        int b[] = new int[26];
        if(s1.length()>s2.length()){
            return false;
        }
        for(int i =0;i<s1.length();i++){
            a[s1.charAt(i)-'a']++;
            b[s2.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
             if(a[i]==b[i]){
                matches++;
             }
        }
        if(matches == 26){
            return true;
        }
        int l=0;
        int r=s1.length();
        while(r<s2.length()){
            if(matches == 26){
                return true;
            }
            int indexIn = s2.charAt(r)-'a';
            int indexOut = s2.charAt(l) - 'a';
            b[indexIn]++;
            if(b[indexIn]==a[indexIn]){
                matches++;
            }
            if(b[indexIn]-1 == a[indexIn]){
                matches--;
            }
            b[indexOut]--;
            if(b[indexOut]==a[indexOut]){
                matches++;
            }
            if(b[indexOut]+1 == a[indexOut]){
               matches--;
            }
            l++;
            r++;
        }
        return matches ==26;
    }

    public boolean checkInclusion2(String s1, String s2) {
        int[] a = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            a[s1.charAt(i) - 'a']++;
        }
        int[] b = new int[26];
        int l = 0, r = 0;
        int count = 0;
        while (r < s2.length()) {
            char c = s2.charAt(r);
            b[c - 'a']++;
            count++;
            if (count == s1.length()) {
                boolean flag = true;
                for (int i = 0; i < 26; i++) {
                    if (b[i] != a[i]) {
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    return true;
                }
                char left = s2.charAt(l);
                b[left - 'a']--;
                l++;
                count = count - 1;
            } else if (count > s1.length()) {
                char left = s2.charAt(l);
                b[left - 'a']--;
                l++;
                count = count - 1;
            }
            r++;
        }
        return false;
    }
}
