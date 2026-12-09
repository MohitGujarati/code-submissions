class Solution {

  int distance(int[]p){
    return p[0]*p[0]+p[1]*p[1];
  }
    public int[][] kClosest(int[][] points, int k) {

    PriorityQueue<int[]> minHeap =
    new PriorityQueue<>((a,b) -> Integer.compare(distance(a), distance(b)));


//inserting Entire coordinate pair [x, y]
    for(int i=0;i<points.length;i++){

      minHeap.offer(points[i]);
    }
// Array of k coordinate pairs$0
    int[][] ans=new int[k][2];

    for(int i=0;i<k;i++){
      ans[i]=minHeap.poll();
    }
        
        return ans;
    }
}