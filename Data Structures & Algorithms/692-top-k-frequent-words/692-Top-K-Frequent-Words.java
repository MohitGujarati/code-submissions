class Solution {

  //NOT IMP
  
    public List<String> topKFrequent(String[] words, int k) {

      HashMap<String,Integer> map= new HashMap<>();

      PriorityQueue<String>minHeap=new PriorityQueue<>((a,b)->{

        if(map.get(a).equals(map.get(b))){
          return b.compareTo(a);
        }
        return Integer.compare(map.get(a),map.get(b));
      });

      for (int i=0;i<words.length;i++){
        map.put(words[i],map.getOrDefault(words[i],0)+1);
      }

      for(String key:map.keySet()){
        minHeap.offer(key);
      
       if(minHeap.size()>k){
        minHeap.poll();
      }
      }
    
      
      List <String> ans =new ArrayList<>();

    for(int i=0;i<k;i++){
      ans.add(minHeap.poll());
    }

    
    Collections.reverse(ans);

    return ans;
        
    }

  
}