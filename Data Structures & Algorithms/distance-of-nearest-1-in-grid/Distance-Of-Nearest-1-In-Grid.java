class Solution {
  public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
    // code here

    int n = grid.length;

    Queue<int[]> queue = new LinkedList<>();

    ArrayList<ArrayList<Integer>> result = new ArrayList<>();

    boolean[][] isVisited = new boolean[n][grid[0].length];

    for (int row = 0; row < grid.length; row++) {


      for (int col = 0; col < grid[row].length; col++) {
      result.add(new ArrayList<>());

        result.get(row).add(0);

        if (grid[row][col] == 1) {
          queue.offer(new int[] {row, col});
          isVisited[row][col] = true;
        }
      }
    }

    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    while (!queue.isEmpty()) {

      int[] curr = queue.poll();
      int row = curr[0];
      int col = curr[1];

      for (int[] dir : directions) {

        int newRow = row + dir[0];
        int newCol = col + dir[1];

        if (newRow >= 0 && newCol >= 0 && newRow < n &&
            newCol < grid[0].length && !isVisited[newRow][newCol]) {

          result.get(newRow).set(newCol, result.get(row).get(col) + 1);
          isVisited[newRow][newCol] = true;
          queue.add(new int[] {newRow, newCol});
        }
      }
    }
    return result;
  }
}
