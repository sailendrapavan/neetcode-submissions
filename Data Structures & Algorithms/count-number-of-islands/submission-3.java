
class Solution {
   
    public int numIslands(char[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count =0;
        for(int i =0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && visited[i][j]==false){
                    makeItVisitableDFS(i,j,visited,grid);
                    count++;
                }
            }
        }
        return count;
    }

    public void makeItVisitableDFS(int row, int col, boolean[][] visited,char[][] grid) {
        if(row<0||row>=grid.length||col<0||col>=grid[0].length||visited[row][col]==true|| grid[row][col]=='0'){
            return;
        }
        visited[row][col] = true;
        makeItVisitableDFS(row+1, col, visited, grid);
        makeItVisitableDFS(row-1, col, visited, grid);
        makeItVisitableDFS(row, col+1, visited, grid);
        makeItVisitableDFS(row, col-1, visited, grid);
    }

    public void makeItVisitable(int row, int col, boolean[][] visited,char[][] grid){
        List<int[]> directions = new ArrayList<int[]>();
        directions.add(new int[]{1,0});
        directions.add(new int[]{-1,0});
        directions.add(new int[]{0,1});
        directions.add(new int[]{0,-1});
        Queue<int[]> queu = new ArrayDeque<int[]>();
        queu.offer(new int[]{row,col});
        visited[row][col]=true;
        while(!queu.isEmpty()){
            int[] point = queu.poll();
            int r = point[0];
            int c = point[1];
            for(int[] dire: directions){
                int nr = dire[0] + r;
                int nc = dire[1] + c;
                if(nr>=0&&nr<grid.length&&nc>=0&&nc<grid[0].length&&visited[nr][nc]==false && grid[nr][nc]=='1') {
                    visited[nr][nc] = true;
                    queu.offer(new int[]{nr,nc});
                }
            }
        }
    }
    
}
