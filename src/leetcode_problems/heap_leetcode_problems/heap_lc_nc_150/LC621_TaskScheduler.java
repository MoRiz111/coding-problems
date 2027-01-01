package leetcode_problems.heap_leetcode_problems.heap_lc_nc_150;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class LC621_TaskScheduler {
    public int leastInterval(char[] tasks, int n) {
    	int time = 0;
        Queue<int[]> maxHeap = new PriorityQueue<>((a,b) ->
        		Integer.compare(b[1], a[1]));
        Map<Character, Integer> map = new HashMap<>();
        int[] freq = new int[26];
        
        for (int i=0; i<tasks.length; i++) {
        	freq[tasks[i]-'A']++;
        }
        
        for (int i=0; i<tasks.length; i++) {
        	maxHeap.add(new int[] {i+'A', freq[i]});
        }
        
        Queue<int[]> removedElt = new ArrayDeque<>();
        
        while (!maxHeap.isEmpty()) {
        	while (map.getOrDefault(maxHeap.peek()[0], 0) != 0) {
        		removedElt.add(maxHeap.remove());
        	}
        	
        	int[] curRem = maxHeap.poll();
        	
        	for (Map.Entry<Character, Integer> entry : map.entrySet()) {
        		if (entry.getValue() > 0) {
        			map.put(entry.getKey(), entry.getValue()-1);
        		}
        	}
        	
        	map.put((char)(curRem[0]+'A'), n);
        	time++;
        	
        	while (!removedElt.isEmpty()) {
        		maxHeap.add(removedElt.poll());
        	}
        }
        
        return time;
    }
}
