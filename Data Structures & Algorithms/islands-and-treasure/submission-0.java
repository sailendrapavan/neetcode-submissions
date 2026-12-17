class Solution {
    public void islandsAndTreasure(int[][] grid) {
        for(int i =0;i<grid.length;i++){
            for(int j =0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                   update(grid, i,j);
                }
            }
        }        
    }


    public void update(int[][] grid, int row, int col){
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        List<int[]> directions = new ArrayList<int[]>();
        directions.add(new int[]{0,1});
        directions.add(new int[]{1,0});
        directions.add(new int[]{0,-1});
        directions.add(new int[]{-1,0});
        Queue<int[]> q = new ArrayDeque<int[]>();
        q.add(new int[]{row,col});
        visited[row][col] = true;
        int count = 0;
        while(!q.isEmpty()){
            int size = q.size();
            count++;
            for(int i=0;i<size;i++) {
                int ele[] = q.poll();
                for(int[] dir : directions){
                    int nr = ele[0] + dir[0];
                    int nc = ele[1] + dir[1];
                    if(nr<0||nc<0||nr>=grid.length||nc>=grid[0].length||grid[nr][nc]==0 
                    || grid[nr][nc]==-1 || visited[nr][nc]==true){
                        continue;
                    }
                    if(grid[nr][nc]==2147483647){
                        grid[nr][nc]=count;
                    }
                    else if(grid[nr][nc]>0){
                        grid[nr][nc]=Math.min(grid[nr][nc],count);
                    }
                    q.offer(new int[]{nr,nc});
                    visited[nr][nc] = true;
                }
            }

        }

    }
}
