package leetcode_problems.heap_leetcode_problems.heap_lc_non_nc_150;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

// O(N)
// */
public class LC692_TopKFrequentWords {
	 public List<String> topKFrequent(String[] words, int k) {
		 Queue<String[]> minHeap = new PriorityQueue<>(
				 Comparator.comparingInt((String[] a) -> Integer.parseInt(a[1]))
	             .thenComparing(a -> a[0], Comparator.reverseOrder()));
		 Map<String, Integer> freq = new HashMap<>();
		 List<String> res = new ArrayList<>();
		 
		 for (String word: words) {
			 freq.put(word, freq.getOrDefault(word, 0)+1);
		 }
		 
		 for (Map.Entry<String, Integer> entry: freq.entrySet()) {
			 minHeap.add(new String[] {entry.getKey(), String.valueOf(entry.getValue())});
			 
			 if (minHeap.size() > k) {
				 minHeap.poll();
			 }
		 }
		 
		 while (!minHeap.isEmpty()) {
			 res.add(minHeap.poll()[0]);
		 }
		
		Collections.reverse(res);
		 
		return res;
	 }
	
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 /**
	  * Heap with HashMap
	  * 
	  * TC - O(N + U.logU) [ N - no. of elements, U - no. of unique elements]
	  * SC -
    public List<String> topKFrequent2(String[] words, int k) {
        Map<String, Integer> freq = new HashMap<>();
        List<String> res = new ArrayList<>();
        
        for (String word: words) {
        	freq.put(word, freq.getOrDefault(word, 0)+1);
        }
        
        PriorityQueue<String[]> maxHeap = new PriorityQueue<>(
        		Comparator.<String[]>comparingInt(a -> Integer.parseInt(a[1]))
                .reversed()
                .thenComparing(a -> a[0]));
        
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
        	maxHeap.add(new String[] {entry.getKey(), String.valueOf(entry.getValue())});
        }
        
        int i = 0;
        
        while (!maxHeap.isEmpty() && i < k) {
        	res.add(maxHeap.poll()[0]);
        }
        
        return res;
    }
}
