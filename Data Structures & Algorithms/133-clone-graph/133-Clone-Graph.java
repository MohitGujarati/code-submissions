/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> neighbors;
    Node() {
        val = 0;
        neighbors = vector<Node*>();
    }
    Node(int _val) {
        val = _val;
        neighbors = vector<Node*>();
    }
    Node(int _val, vector<Node*> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/

class Solution {


    HashMap<Node,Node> map =new HashMap<>();

    public Node cloneGraph(Node node) {

      if(node==null) return null;


      if(map.containsKey(node)){
        return map.get(node);
      }

      Node copy= new Node(node.val);

      map.put(node,copy);

      for(Node next:node.neighbors){
        copy.neighbors.add(cloneGraph(next));
      }

      return copy;

    }
}
