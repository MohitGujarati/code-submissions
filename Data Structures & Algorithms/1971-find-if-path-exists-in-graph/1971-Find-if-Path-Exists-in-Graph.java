class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {


//Create an adjecency list 
      ArrayList<ArrayList<Integer>>graph=new ArrayList<>();

      for(int i=0;i<n;i++){
        graph.add(new ArrayList<>());
      }

      for(int[] edge:edges){
        int u=edge[0];
        int v=edge[1];
        
        graph.get(u).add(v);
        graph.get(v).add(u);
      }

//create an queue to iterate the unvisited and store visited in visited[]
      Queue<Integer> queue= new LinkedList<>();
      boolean[] visited =new boolean[n];

//add our source as ift elemet and makar it as visited 
      queue.offer(source);
      visited[source]=true;

      while(!queue.isEmpty()){
//get the first element out as of now it will source 

        int curr=queue.poll();
//if curr is the sorce return it 
        if(curr==destination){
          return true;
        }

//explore the next element of curr

        for(int next:graph.get(curr)){

//if the next elemeny is not visited add it visited[] and in queue to explore it next 
          if(!visited[next]){
            visited[next]=true;
            queue.offer(next);
          }
        }
      }
      return false;

    }
}