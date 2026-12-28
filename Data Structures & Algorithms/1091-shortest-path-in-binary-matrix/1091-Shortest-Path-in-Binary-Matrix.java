class Solution {
  public int shortestPathBinaryMatrix(int[][] grid) {

    int n = grid.length;

    boolean[][] isVisited = new boolean[n][n];
    Queue<int[]> queue = new LinkedList<>();
    int distance = 1;

    //if the first block is 1 or the last right block is 1
    //in that case we wont start or find an end as clear path

    if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) {
      return -1;
    }

    //add the first into queue

    queue.offer(new int[] { 0, 0 });
    isVisited[0][0] = true;

    //directions
    int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 }, { -1, -1 }, { -1, 1 }, { 1, -1 }, { 1, 1 } };

    while (!queue.isEmpty()) {
      int size = queue.size();

      for (int i = 0; i < size; i++) {
        int[] curr = queue.poll();
        int row = curr[0];
        int col = curr[1];

        if (row == n - 1 && col == n - 1) {
          return distance;
        }

        for (int[] dir : directions) {
          int newRow = row + dir[0];
          int newCol = col + dir[1];

          //Boundry condition

          if (newRow >= 0 && newCol >= 0 && newRow < n && newCol < n && !isVisited[newRow][newCol]
              && grid[newRow][newCol] == 0) {

            isVisited[newRow][newCol] = true;
            queue.offer(new int[] { newRow, newCol });
          }
        }

      }
      distance++;
    }
    return -1;
  }

}