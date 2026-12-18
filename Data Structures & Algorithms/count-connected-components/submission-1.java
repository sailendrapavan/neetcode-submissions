class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            list.add(i,new ArrayList<>());
        }
        for(int[] edge: edges){
            list.get(edge[0]).add(edge[1]);
            list.get(edge[1]).add(edge[0]);
        }
        HashSet<Integer> visited = new HashSet<>();
        int count =0;
        for(int i=0;i<n;i++){
            int elementsVisited = dfs(i,visited,list,-1);
            if(elementsVisited>0){
                count++;
            }
        }
        return count;
    }

    public int dfs(int element, HashSet<Integer> visited, List<List<Integer>> list, int previous){
        if(visited.contains(element)){
            return 0;
        }
        visited.add(element);
        int count  = 1;
        for(int ele: list.get(element)){
            if(ele==previous){
                continue;
            }
            count = count + dfs(ele,visited,list,element);
        }
        return count;
    }


    
}
