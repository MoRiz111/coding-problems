package leetcode_problems.stack_leetcode_problems.stack_lc_non_nc_150;

import java.util.ArrayDeque;
import java.util.Deque;

import leetcode_problems.linked_list_leetcode_problems.ListNode;

public class LC2289_StepsToMakeArrayNonDecreasing {
	 public int totalSteps(int[] nums) {
		 Deque<int[]> stack = new ArrayDeque<>();
		 int res = 0;
		 
		 for (int num: nums) {
			 int maxSteps = 0;
			 
			 while (!stack.isEmpty() && stack.peek()[0] <= num) {
				 maxSteps = Math.max(maxSteps, stack.pop()[1]);
			 }
			 
			 int steps = (stack.isEmpty()) ? 0 : maxSteps + 1;
			 res = Math.max(steps, res);
			 
			 stack.push(new int[] {num, steps});
		 }
		 
		 return res;
	 }
	
	/**
	 * Incorrect solution, but even if corrected,
	 * it is not as efficient as Min. Stack solution.
	 */
    public int totalStepsUsingLinkedList(int[] nums) {
        if (nums.length == 1) {
        	return 0;
        }
        
        int steps = 0;
        boolean isReady = false;
        
        ListNode start = new ListNode(nums[0]);
        
        ListNode cur = start;
        
        for (int i = 1; i<nums.length; i++) {
        	cur.next = new ListNode(nums[i]);
        	cur = cur.next;
        }
        
        while (!isReady) {
        	ListNode prev = start;
        	cur = start.next;
        	isReady = true;
        	
        	while (cur != null) {
        		if (prev.val > cur.val) {
        			prev.next = cur.next;
        			isReady = false;
        		} else {
        			prev = prev.next;
        		}
        		
        		cur = cur.next;
        	}
        	
        	if (!isReady) {
        		steps++;
        	}
        }
        
        return steps;
    }
}
