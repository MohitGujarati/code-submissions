class Solution {

  public int lastStoneWeight(int[] stones) {

    PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));

    for (int stone : stones) {
      maxHeap.offer(stone);
    }

//if heap has more than 2 so we call poll
    while (maxHeap.size() > 1) {
      int y = maxHeap.poll();
      int x = maxHeap.poll();

      int weight = y - x;

      if (weight > 0) {
        maxHeap.offer(weight);
      }
    }

    return maxHeap.isEmpty() ? 0 : maxHeap.peek();
  }
}