class Solution {
  public String[] findRelativeRanks(int[] score) {

    PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));

    HashMap<Integer, Integer> map = new HashMap<>();
    String[] ans = new String[score.length];

    for (int i = 0; i < score.length; i++) {
      maxHeap.offer(score[i]);
      map.put(score[i], i);
    }

    int rank = 1;
//Max heap keeps larger values in the bottom so poll will give us smaller values first 
    while (!maxHeap.isEmpty()) {
      int key = maxHeap.poll();
      int index = map.get(key);

      if (rank == 1) {
        ans[index] = "Gold Medal";
      } else if (rank == 2) {
        ans[index] = "Silver Medal";
      } else if (rank == 3) {
        ans[index] = "Bronze Medal";
      } else {
        ans[index] = String.valueOf(rank);
      }

      rank++;

    }

    return ans;

  }
}