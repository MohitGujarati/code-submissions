class Solution {
    public int numIslands(char[][] grid) {

      boolean[][] isVisited = new boolean[grid.length][grid[0].length];

      int count=0;

      for(int row=0;row<grid.length;row++){
        for(int col=0;col<grid[row].length;col++){

          if(grid[row][col]=='1' && isVisited[row][col]==false){
            Dfs(grid,isVisited,row,col);
            count++;
          }
        }
      }

      return count;
        
    }

    public void Dfs(char[][] grid,boolean[][] isVisited,int row ,int col){

      if(row<0 || col<0 ||row>=grid.length||col>=grid[0].length||
      
      isVisited[row][col]==true||grid[row][col]=='0'

       ){
        return;
       }

       isVisited[row][col]=true;

       Dfs(grid,isVisited,row-1,col);
       Dfs(grid,isVisited,row+1,col);
       Dfs(grid,isVisited,row,col-1);
       Dfs(grid,isVisited,row,col+1);
    }
}

