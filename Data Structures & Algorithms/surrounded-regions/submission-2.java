class Solution {
    public void solve(char[][] board) {
        List<int[]> borderZeroes = new ArrayList<int[]>();
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < n; i++) {
            if (board[0][i] == 'O') {
                borderZeroes.add(new int[] {0, i});
            }
            if (board[m - 1][i] == 'O') {
                borderZeroes.add(new int[] {m - 1, i});
            }
        }
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O') {
                borderZeroes.add(new int[] {i, 0});
            }
            if (board[i][n - 1] == 'O') {
                borderZeroes.add(new int[] {i, n - 1});
            }
        }
        for(int[] point : borderZeroes){
            dfs(point[0],point[1],board,visited);
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O' && visited[i][j] == false) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    public void dfs(int row, int col, char[][] board, boolean[][] visited) {
        int m = board.length;
        int n = board[0].length;
        if (row < 0 || row >= m || col < 0 || col >= n || board[row][col] != 'O'
            || visited[row][col] == true) {
            return;
        }
        visited[row][col] = true;
        dfs(row, col + 1, board, visited);
        dfs(row + 1, col, board, visited);
        dfs(row - 1, col, board, visited);
        dfs(row, col - 1, board, visited);
    }

    public void solvebfs(char[][] board) {
        Queue<int[]> borderZeroes = new ArrayDeque<int[]>();
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < n; i++) {
            if (board[0][i] == 'O') {
                borderZeroes.offer(new int[] {0, i});
                visited[0][i] = true;
            }
            if (board[m - 1][i] == 'O') {
                borderZeroes.offer(new int[] {m - 1, i});
                visited[m - 1][i] = true;
            }
        }
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O') {
                borderZeroes.offer(new int[] {i, 0});
                visited[i][0] = true;
            }
            if (board[i][n - 1] == 'O') {
                borderZeroes.offer(new int[] {i, n - 1});
                visited[i][n - 1] = true;
            }
        }
        bfs(borderZeroes, board, visited);
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O' && visited[i][j] == false) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    public void bfs(Queue<int[]> borderZeroes, char[][] board, boolean[][] visited) {
        int m = board.length;
        int n = board[0].length;
        List<int[]> directions = new ArrayList<int[]>();
        directions.add(new int[] {0, 1});
        directions.add(new int[] {1, 0});
        directions.add(new int[] {-1, 0});
        directions.add(new int[] {0, -1});
        while (!borderZeroes.isEmpty()) {
            int ele[] = borderZeroes.poll();
            int row = ele[0];
            int col = ele[1];
            for (int[] dir : directions) {
                int newRow = ele[0] + dir[0];
                int newCol = ele[1] + dir[1];
                if (newRow < 0 || newRow >= m || newCol < 0 || newCol >= n
                    || board[newRow][newCol] != 'O' || visited[newRow][newCol] == true) {
                    continue;
                }
                visited[newRow][newCol] = true;
                borderZeroes.add(new int[] {newRow, newCol});
            }
        }
    }
}
