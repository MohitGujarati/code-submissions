class Solution {
  public int orangesRotting(int[][] grid) {

    int n = grid.length;

    Queue<int[]> queue = new LinkedList<>();
    int mins = 0;
    int fresh = 0;

    //traverse entire gird

    for (int row = 0; row < n; row++) {
      for (int col = 0; col < grid[row].length; col++) {

        if (grid[row][col] == 1) {
          fresh++;
        }

        if (grid[row][col] == 2) {
          queue.offer(new int[] { row, col });

        }

      }
    }
    int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

    while (!queue.isEmpty() && fresh > 0) {
      int size = queue.size();

      for (int i = 0; i < size; i++) {
        int[] curr = queue.poll();
        int row = curr[0];
        int col = curr[1];

        for (int[] dir : directions) {
          int newRow = row + dir[0];
          int newCol = col + dir[1];

          if (newRow >= 0 && newCol >= 0 && newRow < n && newCol < grid[0].length && grid[newRow][newCol] != 0) {

            if (grid[newRow][newCol] == 1) {
              grid[newRow][newCol] = 2;
              fresh--;
              queue.add(new int[] { newRow, newCol });
            }
          }
        }
      }
      mins++;
    }
    if(fresh==0){
      return mins;
    }else return -1;
  }

}