class Solution {

    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        while(maxHeap.size() >1){
          int y= maxHeap.poll();
          int x =maxHeap.poll();

          int weight=y-x;

          if(weight>0){
            maxHeap.offer(weight);
          }
        }

        return maxHeap.isEmpty()?0:maxHeap.peek();
    }
}