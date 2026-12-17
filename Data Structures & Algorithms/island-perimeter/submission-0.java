class Solution {
    public int islandPerimeter(int[][] grid) {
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