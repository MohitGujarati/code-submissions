
class Solution {
    public int leastInterval(char[] tasks, int n) {

        HashMap<Character, Integer> map = new HashMap<>();

        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>((a,b) -> Integer.compare(b,a));

        Queue<int[]> cooldown = new LinkedList<>();

        // Step 1: Count frequencies
        for (int i = 0; i < tasks.length; i++) {
            map.put(tasks[i], map.getOrDefault(tasks[i],0) + 1);
        }

        for (int freq : map.values()) {
            maxHeap.offer(freq);
        }

        int time = 0;

        // Step 2: Execute tasks and manage cooldown
        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {

            time++;

            // Return available tasks to the heap
            if (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                maxHeap.offer(cooldown.poll()[0]);
            }

            // Execute the most frequent available task
            if (!maxHeap.isEmpty()) {

                int remaining = maxHeap.poll() - 1;

                // Put unfinished task into cooldown
                if (remaining > 0) {
                    cooldown.offer(new int[]{remaining, time + n + 1});
                }
            }
        }

        // Step 3: Return total execution time
        return time;    
    }
}

/*
Remember the logic:

HashMap: Counts task frequencies.

Max heap: Chooses the highest-frequency available task.

Queue: Holds tasks that are cooling down.

Time: Increases for every execution or idle interval.$0
*/