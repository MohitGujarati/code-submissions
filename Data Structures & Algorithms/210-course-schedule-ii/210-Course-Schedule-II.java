class Solution {
  public int[] findOrder(int numCourses, int[][] prerequisites) {

      //Directed adj list

        ArrayList<ArrayList<Integer>> graph=new ArrayList<>();

        int[] indegree=new int[numCourses];

        for(int i=0;i<numCourses;i++){
          graph.add(new ArrayList<>());
        }
        for(int[] edge:prerequisites){
             int u = edge[1];
             int v= edge[0];

            graph.get(u).add(v);
            indegree[v]++;

         }

         Queue<Integer> queue=new LinkedList<>();
         int count=0;
         int[] result=new int[numCourses];

         for(int i=0;i<numCourses;i++){
           if(indegree[i]==0){
          queue.offer(i);
         }
       }


         while(!queue.isEmpty()){

          int curr=queue.poll();
          result[count]=curr;
          count++;


          for(int next:graph.get(curr)){
            indegree[next]--;

            if(indegree[next]==0){
              queue.offer(next);
            }
          }
         }

         if(count==numCourses){
          return result;
         }else{
          return new int[0];
         }

      }
}
