package pradeepshah.SpringProject.demo.DSA.graph;

/**
 * Input: grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],
 * [0,1,1,0,1,0,0,0,0,0,0,0,0],[0,1,0,0,1,1,0,0,1,0,1,0,0],[0,1,0,0,1,1,0,0,1,1,1,0,0],
 * [0,0,0,0,0,0,0,0,0,0,1,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,0,0,0,0,0,0,1,1,0,0,0,0]]
 * output: 6
 *
 * timeComplexity: O(R X C)
 * spaceComplexity: O(R X C)
 */

class LargestIsland {
    int[] dx = {0,0,-1,1};
    int[] dy = {-1,1,0,0};

    int dfs(int[][] grid, int r, int c, int i, int j, boolean[][] visited){
        visited[i][j] = true;
        int currArr = 1;
        for(int k = 0; k < 4; k++){
            int xi = i + dx[k];
            int yj = j + dy[k];
            if(xi >= 0 && xi < r && yj >= 0 && yj < c && !visited[xi][yj] && grid[xi][yj] == 1){
                currArr += dfs(grid, r, c, xi, yj, visited);
            }
        }
        return currArr;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        boolean[][] visited = new boolean[r][c];
        int largestIsland = Integer.MIN_VALUE;
        for(int i=0; i<r;i++){
            for(int j=0;j<c;j++){
                if(!visited[i][j] && grid[i][j] == 1){
                    int currIslandArea = dfs(grid, r, c, i, j, visited);
                    largestIsland = Math.max(largestIsland, currIslandArea);
                }
            }
        }
        return largestIsland==Integer.MIN_VALUE ? 0 : largestIsland;
    }
}