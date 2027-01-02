class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder res = new StringBuilder();
        while(columnNumber>0){
            columnNumber--;
            int offset = columnNumber%26;
            res.append((char)('A'+offset));
            columnNumber = columnNumber/26;
        }
        return res.reverse().toString();
    }

    public String convertToTitle123(int n) {
        long block = 26;
        int len = 1;
        long rem = n;
        while (rem > block) {
            rem -= block;
            block *= 26;
            len++;
        }
        rem--;
        char[] out = new char[len];
        for (int i = len - 1; i >= 0; i--) {
            out[i] = (char) ('A' + rem % 26);
            rem /= 26;
        }
        return new String(out);
    }
}