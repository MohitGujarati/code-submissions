class Solution {
  public int[] topKFrequent(int[] nums, int k) {

    HashMap<Integer, Integer> map = new HashMap<>();

    PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(map.get(a), map.get(b)));

    for (int i = 0; i < nums.length; i++) {
      map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

    
    }
    
      for (int key :map.keySet()) {
        minHeap.offer(key);

        if(minHeap.size()>k){
          minHeap.poll();
        }
      }

      int[] ans =new int[k];

      for(int i=0;i<k;i++){
        ans[i]=minHeap.poll();
      }

      return ans;

  }
}