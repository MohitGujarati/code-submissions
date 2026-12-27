class Solution {

  public int findCircleNum(int[][] isConnected) {

    int n = isConnected.length;
    boolean[] visited = new boolean[n];
    Queue<Integer> queue = new LinkedList<>();
    int count = 0;

    for (int i = 0; i < n; i++) {
      if (!visited[i]) { 
     // can also be sovled by -> bfs(isConnected, visited, i);
     dfs(isConnected,visited,i);
        count++;
      }
    }

    return count;

  }

  private void dfs(int[][] isConnected,boolean[] visited,int curr){

    visited[curr]=true;

    for(int next=0;next<isConnected.length;next++){
      if(isConnected[curr][next]==1 && !visited[next]){
        dfs(isConnected,visited,next);
      }
    }

  }

  private void bfs(int[][] isConnected, boolean[] visited, int i) {

    Queue<Integer> queue = new LinkedList<>();
    queue.offer(i);
    visited[i] = true;

    while (!queue.isEmpty()) {
      int curr = queue.poll();

      for (int next = 0; next < isConnected.length; next++) {

        if (isConnected[curr][next] == 1 && !visited[next]) {
          visited[next] = true;
          queue.offer(next);
        }
      }

    }
  }

}