package non_leetcode_problems.heap_non_leetcode_problems;

import java.util.Collections;
import java.util.PriorityQueue;

public class MinCostToConnectRopes {
	/**
	 * Min. Heap
	 * TC - O(N.logN)
	 * SC - O(N)
	 */
    public int minCost(int[] arr) {
    	if (arr.length == 1) {
    		return 0;
    	}
    	
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>();
        int cost = 0;
        
        for (int rope: arr) {
        	maxHeap.offer(rope);
        }
        
        while (maxHeap.size() > 1) {
        	int first = maxHeap.poll();
        	int second = maxHeap.poll();
        	
        	int cur = first + second;
        	cost += cur;
        	maxHeap.offer(cur);
        }
        
        return cost;
        
    }
}
