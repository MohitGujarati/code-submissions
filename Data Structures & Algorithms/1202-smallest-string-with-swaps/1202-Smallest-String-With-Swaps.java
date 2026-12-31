class Solution {
  public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {


      int n=s.length();

//adjecency list
      ArrayList<ArrayList<Integer>> graph= new ArrayList<>();

      for(int i=0;i<n;i++){
        graph.add(new ArrayList<>());
      }

      for(List<Integer> edges:pairs){

        int u=edges.get(0);
        int v=edges.get(1);

        graph.get(u).add(v);
        graph.get(v).add(u);
      }

      boolean[] isVisited=new boolean[n];
      char[] result=s.toCharArray();

      for(int i=0;i<n;i++){

        if(!isVisited[i]){

          ArrayList<Integer> indices = new ArrayList<>();
          ArrayList<Character> chars=new ArrayList<>();

          Dfs(graph,isVisited,indices,i);


          for(int index:indices){
            chars.add(s.charAt(index));
          }
          Collections.sort(indices);
          Collections.sort(chars);


          for(int j=0;j<indices.size();j++){
            result[indices.get(j)] =chars.get(j);
          }
            }
          }

          return new String(result);
    }

  public void Dfs(ArrayList<ArrayList<Integer>> graph,boolean[] isVisited,ArrayList<Integer> indices,int index){


      isVisited[index]=true;

      indices.add(index);


      for(int next:graph.get(index)){

        if(!isVisited[next]){
          Dfs(graph,isVisited,indices,next);
        }

    }
  }
}
