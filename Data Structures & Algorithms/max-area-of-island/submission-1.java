class Solution {

    public int maxAreaOfIsland(int[][] grid) {
        int count = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    count = Math.max(count,bfsVersion2(i, j, visited, grid));
                }
            }
        }
        return count;
    }

    public int bfsVersion2(int row, int collumn, boolean[][] visited, int[][] grid) {
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{row,collumn});
        visited[row][collumn] = true;
        List<int[]> directions = new ArrayList<int[]>();
        directions.add(new int[]{0,1});
        directions.add(new int[]{1,0});
        directions.add(new int[]{-1,0});
        directions.add(new int[]{0,-1});
        int count = 1;
        while(!queue.isEmpty()){
            int[] ele = queue.poll();
            for(int[] dir: directions){
                int newRow = ele[0] + dir[0];
                int newCol = ele[1] + dir[1];
                if(newRow<0||newRow>=grid.length||newCol<0||newCol>=grid[0].length||
                visited[newRow][newCol]==true|| grid[newRow][newCol]==0){
                    continue;
                }
                visited[newRow][newCol] = true;
                queue.add(new int[]{newRow,newCol});
                count++;
            }
        }
        return count;
    }
}
