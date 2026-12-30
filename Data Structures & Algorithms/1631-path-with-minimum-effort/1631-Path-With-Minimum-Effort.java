class Solution {
  public int minimumEffortPath(int[][] heights) {

        int m = heights.length;
        int n = heights[0].length;

        int[][] dist= new int[m][n];

        for(int[] row:dist){
          Arrays.fill(row,Integer.MAX_VALUE);
        }


    PriorityQueue <int[]> minHeap  = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));

    dist[0][0]=0;
    minHeap.offer(new int[]{0,0,0});

    int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

    while(!minHeap.isEmpty()){

      int[] curr = minHeap.poll();

      int effort  =curr[0];
      int row = curr[1];
      int col = curr[2];

//skiptdated effort
      if(effort > dist[row][col]){
        continue;
      }
//check destination
      if(row== m-1 && col== n-1){
        return effort;
      }
//explore the directions
      for(int[] dir :directions){

        int newRow=row+dir[0];
        int newCol=col+dir[1];

        //check boundaries

        if(newRow >=0 && newCol>=0
        && newRow<m && newCol <n
        ){
          //calculate height diffrence
          int diff=Math.abs(heights[row][col]
          -heights[newRow][newCol]);


          int newEffort=Math.max(effort,diff);

          if(newEffort <dist[newRow][newCol]){

            //update distance

            dist[newRow][newCol]=newEffort;

            //add to min heap

            minHeap.offer(new int[] {newEffort,newRow,newCol});


          }
        }
        }
      }
       return 0;
    }

}
