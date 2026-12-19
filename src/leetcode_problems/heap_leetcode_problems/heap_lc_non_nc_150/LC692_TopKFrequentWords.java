package leetcode_problems.heap_leetcode_problems.heap_lc_non_nc_150;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Heap with HashMap
 * 
 * TC - O(N + U.logU) [ N - no. of elements, U - no. of unique elements]
 * SC - O(N)
 */
public class LC692_TopKFrequentWords {
    public List<String> topKFrequent(String[] words, int k) {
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
