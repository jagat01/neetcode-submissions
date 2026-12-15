class Solution {
    public int[] topKFrequent(int[] nums, int k) {
     // Create a frequency map to count occurrences of each number
        Map<Integer, Integer> frequencyMap = new HashMap<>();
      
        // Count the frequency of each number in the array
        for (int num : nums) {
            frequencyMap.merge(num, 1, Integer::sum);
        }
      
        // Create a min heap that sorts entries by their frequency (value)
        // Using a min heap of size k ensures we keep the k most frequent elements
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = 
            new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
      
        // Process each entry from the frequency map
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            // Add the current entry to the heap
            minHeap.offer(entry);
          
            // If heap size exceeds k, remove the element with minimum frequency
            // This ensures we always keep the k most frequent elements
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
      
        // Convert the heap entries to an array of keys (the actual numbers)
        // The heap now contains exactly k entries with the highest frequencies
        return minHeap.stream()
            .mapToInt(Map.Entry::getKey)
            .toArray();
       
    }
}
