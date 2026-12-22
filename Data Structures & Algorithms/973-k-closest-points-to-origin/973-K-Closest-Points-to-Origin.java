class Solution {

  int distance(int[] p) {
    return p[0] * p[0] + p[1] * p[1];
  }

  public int[][] kClosest(int[][] points, int k) {

    PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(distance(b), distance(a)));

    //inserting Entire coordinate pair [x, y]
    for (int i = 0; i < points.length; i++) {

      maxHeap.offer(points[i]);

      //remove larger values
      if (maxHeap.size() > k) {
        maxHeap.poll();
      }
    }
    // Array of k coordinate pairs
    int[][] ans = new int[k][2];

    //add those items into ans arr
    for (int i = 0; i < k; i++) {
      ans[i] = maxHeap.poll();
    }

    return ans;
  }
}