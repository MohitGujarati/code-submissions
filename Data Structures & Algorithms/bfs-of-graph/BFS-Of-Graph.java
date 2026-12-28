class Solution {
  public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
    // code here

    boolean[] isVisited = new boolean[adj.size()];

    Queue<Integer> queue = new LinkedList<>();

    ArrayList<Integer> result = new ArrayList<>();

    queue.offer(0);
    isVisited[0] = true;

    while (!queue.isEmpty()) {

      int curr = queue.poll();
      result.add(curr) ;

      for (int next : adj.get(curr)) {

        if (!isVisited[next]) {

          isVisited[next] = true;
          queue.offer(next);
         }
      }
    }
    return result;
  }
}
