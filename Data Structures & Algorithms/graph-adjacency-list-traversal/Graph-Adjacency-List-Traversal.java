class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {
        // code here


        ArrayList<ArrayList<Integer>>graph=new ArrayList<>();


        for(int i=0;i<V;i++){
            graph.add(new ArrayList<>());
        }


        for(int[]edge :edges){
            int u=edge[0];
            int v=edge[1];



            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return graph;


    }

}
