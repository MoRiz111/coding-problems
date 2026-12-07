package leetcode_problems.heap_leetcode_problems.heap_lc_nc_150;

import java.util.PriorityQueue;

/**
 * Min. Heap
 */
public class LC703_KthLargestElementInStream {
	PriorityQueue<Integer> heap = new PriorityQueue<Integer>();
	private int k;
	
	/**
	 * TC - O(N.logK) 
	 * SC - O(K)
	 */
    public LC703_KthLargestElementInStream(int k, int[] nums) {
    	this.k = k;
    	
    	for (int num: nums) {
    		heap.add(num);
    		
    		if (heap.size() > k) {
    			heap.poll();
    		}
    	}

//Not needed, if we are using 'k' as instance variable
//    	if (nums.length < k) {
//    		heap.add(-10001);
//    	}
    }
    
    public int add(int val) {
    	heap.add(val);
    	
    	if (heap.size() > k) {
    		heap.poll();
    	}
    	
    	
    	return heap.peek();
    }
}
