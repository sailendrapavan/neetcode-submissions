class Solution {
    public int findJudgeNoodOne(int n, int[][] trust) {
        int [][] arr = new int[n][n];
        HashSet<Integer> set = new HashSet<Integer>();
        for(int[] t: trust){
            arr[t[0]-1][t[1]-1]=1;
            set.add(t[0]-1);
        }
        for(int i =0;i<n;i++){
            if(!set.contains(i)){
                int count =0;
                for(int j=0;j<n;j++){
                    if(i==j){
                        continue;
                    }
                    if(arr[j][i]==1){
                        count++;
                    }
                }
                if(count==n-1){
                    return i+1;
                }
            }
        }
        return -1;
    }

    public int findJudgeNotEfficent(int n, int[][] trust) {
        HashMap<Integer,Integer> incoming = new HashMap<>();
        HashMap<Integer,Integer> outgoing = new HashMap<>();
        for(int[] t: trust){
            outgoing.put(t[0], outgoing.getOrDefault(t[0], 0)+1);
            incoming.put(t[1], incoming.getOrDefault(t[1], 0)+1);
        }
        if(n==1){
            return 1;
        }
        for(int i=1;i<=n;i++){
            if(incoming.get(Integer.valueOf(i))!=null && incoming.get(Integer.valueOf(i))==n-1 && outgoing.get(Integer.valueOf(i))==null){
                return i;
            }
        }
        return -1;
    }

    public int SUbfindJudge(int n, int[][] trust) {
        int[] incoming = new int[n + 1];
        int[] outgoing = new int[n + 1];

        for (int[] t : trust) {
            outgoing[t[0]]++;
            incoming[t[1]]++;
        }

        for (int i = 1; i <= n; i++) {
            if (outgoing[i] == 0 && incoming[i] == n - 1) {
                return i;
            }
        }

        return -1;
    }

        public int findJudge(int n, int[][] trust) {
        int[] delta = new int[n + 1];

        for (int[] t : trust) {
            delta[t[0]] -= 1;
            delta[t[1]] += 1;
        }

        for (int i = 1; i <= n; i++) {
            if (delta[i] == n - 1) {
                return i;
            }
        }

        return -1;
    }
}