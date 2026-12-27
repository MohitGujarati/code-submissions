class Solution {
  public int[][] floodFill(int[][] image, int sr, int sc, int color) {

    int oldColor = image[sr][sc];

    if (oldColor == color)
      return image;

    dfs(image, sr, sc, oldColor, color);
    return image;

  }

  private void dfs(int[][] image, int r, int c, int oldColor, int color) {
    if (r < 0 || c < 0 ||r >= image.length || c >= image[0].length ||  image[r][c] != oldColor) {
      return;
    }

    //change the color to new color 
    image[r][c] = color; 
    
    //call all the colors 
        dfs(image, r - 1, c, oldColor, color);
        dfs(image, r + 1, c, oldColor, color);
        dfs(image, r, c - 1, oldColor, color);
        dfs(image, r, c + 1, oldColor, color);

  }
}