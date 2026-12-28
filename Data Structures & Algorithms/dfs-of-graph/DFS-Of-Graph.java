class Solution {
  public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
    // code here

    int n = adj.size();

    boolean[] isVisited = new boolean[n];
    ArrayList<Integer> result = new ArrayList<>();


      Dfs(adj, isVisited, result, 0);


          return result;

  }

  public void Dfs(ArrayList<ArrayList<Integer>> adj, boolean[] isVisited,
                  ArrayList<Integer> result, int index) {

    isVisited[index] = true;
    result.add(index);

    for (int next : adj.get(index)) {

      if (!isVisited[next]) {

        Dfs(adj, isVisited, result, next);
      }
    }
  }
}
