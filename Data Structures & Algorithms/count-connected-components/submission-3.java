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
            if(!visited.contains(i)){
                dfs(i,visited,list);
                count++;
            }
        }
        return count;
    }

    public void dfs(int element, HashSet<Integer> visited, List<List<Integer>> list){
        if(visited.contains(element)){
            return;
        }
        visited.add(element);
        for(int ele: list.get(element)){
            if(!visited.contains(ele)){
                dfs(ele, visited, list);
            }
        }
    }
}
