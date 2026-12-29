class Solution {
  public int orangesRotting(int[][] grid) {

    int n = grid.length;

    Queue<int[]> queue = new LinkedList<>();
    int mins = 0;
    int fresh = 0;

    //traverse entire gird

    for (int row = 0; row < n; row++) {
      for (int col = 0; col < grid[row].length; col++) {

        //count fresh
        if (grid[row][col] == 1) {
          fresh++;
        }
        //add rotten
        if (grid[row][col] == 2) {
          queue.offer(new int[] { row, col });

        }

      }
    }

    // get the directions
    int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
    // start of BFS
    while (!queue.isEmpty() && fresh > 0) {
      int size = queue.size();

      //remove current orange and extract its coordinates
      for (int i = 0; i < size; i++) {
        int[] curr = queue.poll();
        int row = curr[0];
        int col = curr[1];
        //explore all four adjecent cells to spread the rot
        for (int[] dir : directions) {
          int newRow = row + dir[0];
          int newCol = col + dir[1];

          //check the broundry

          if (newRow >= 0 && newCol >= 0 && newRow < n && newCol < grid[0].length && grid[newRow][newCol] != 0) {

            //change fresh to rotten and subtact its count and add to queue as it is rotten now
            if (grid[newRow][newCol] == 1) {
              grid[newRow][newCol] = 2;
              fresh--;
              queue.add(new int[] { newRow, newCol });
            }
          }
        }
      }
      //increase the min
      mins++;
    }
    //if we dont have fresh tell mins else return -1;
    if (fresh == 0) {
      return mins;
    } else
      return -1;
  }

}
