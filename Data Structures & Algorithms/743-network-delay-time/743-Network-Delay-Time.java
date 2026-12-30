class Solution {
  public int networkDelayTime(int[][] times, int n, int k) {

    ArrayList<ArrayList<int[]>> graph = new ArrayList<>();

    for (int i = 0; i <= n; i++) {
      graph.add(new ArrayList<>());

    }

    for (int[] edges : times) {
      int u = edges[0];
      int v = edges[1];

      int weight = edges[2];

      graph.get(u).add(new int[] { v, weight });
    }

    //shortest path

    int[] dist = new int[n+1];

    Arrays.fill(dist, Integer.MAX_VALUE);

    PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

    dist[k] = 0;

    queue.offer(new int[] { 0, k });

    while (!queue.isEmpty()) {

      int[] curr = queue.poll();

      int distance = curr[0];
      int node = curr[1];

      if (distance > dist[node]) {
        continue;
      }

      for (int[] neighbour : graph.get(node)) {

        int next = neighbour[0];
        int weight = neighbour[1];

        if (distance + weight < dist[next]) {
          dist[next] = distance + weight;

          queue.offer(new int[] { dist[next], next });
        }
      }
    }

    int maxTime = 0;

    for (int i = 1; i <= n; i++) {
      if (dist[i] == Integer.MAX_VALUE) {
        return -1;
      }
      maxTime = Math.max(maxTime, dist[i]);
    }

    return maxTime;
  }

}
