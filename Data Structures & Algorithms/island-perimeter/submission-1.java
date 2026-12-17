class Solution {
    
    public int islandPerimeter(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[]{i,j});
                    visited[i][j] = true;
                    int perimter = 0;
                    while(!queue.isEmpty()) {
                        int [] cell = queue.poll();
                        int x =cell[0], y= cell[1];
                        for(int [] dr: directions){
                            int nx = x + dr[0], ny = y+dr[1];
                            if (nx < 0 || ny < 0 || nx >= rows ||
                                ny >= cols || grid[nx][ny] == 0) {
                                    perimter++;
                            }
                            else if (!visited[nx][ny] && grid[nx][ny]==1){
                                visited[nx][ny] = true;
                                queue.offer(new int[]{nx, ny});
                            }
                        }
                    }
                    return perimter;
                }
            }
        }
        return 0;
    }
    
    
    
    public int islandPerimeterIteration(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int boundary =  0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(!visited[i][j] && grid[i][j] == 1) {
                    boundary = boundary + perimiter(i,j,grid);
                    visited[i][j] = true;
                }
            }
        }
        return boundary;
    }

    public int perimiter(int m, int n, int[][] grid) {
        List<Integer[]> list = new LinkedList<>();
        list.add(new Integer[]{m + 1, n});
        list.add(new Integer[]{m - 1, n});
        list.add(new Integer[]{m, n + 1});
        list.add(new Integer[]{m, n - 1});
        int boundary = 0;
        for (Integer[] i : list) {
            int row = i[0];
            int col = i[1];
            if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] == 0) {
                boundary = boundary + 1;
            }
        }
        return boundary;
    }


}