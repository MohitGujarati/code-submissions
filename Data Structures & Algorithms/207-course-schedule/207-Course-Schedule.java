class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites  ) {

      ArrayList<ArrayList<Integer>> graph= new ArrayList<>();
      int[] indegree= new int[numCourses];


      for(int i =0 ;i<numCourses;i++){
        graph.add(new ArrayList<>());
      }

      for(int[] edge : prerequisites){

        int u = edge[1];
        int v = edge[0];

        graph.get(u).add(v);

        indegree[v]++;
      }

      Queue <Integer> queue =new LinkedList<>();

      for(int i=0;i<numCourses;i++){

        if(indegree[i]==0){
          queue.offer(i);
        }
      }

      int count=0;


      while(!queue.isEmpty()){

        int curr=queue.poll();
        count++;

        for(int next :graph.get(curr)){

          indegree[next]--;

          if(indegree[next]==0){
            queue.offer(next);

             }
        }

      }

      return count==numCourses;

    }
  }
