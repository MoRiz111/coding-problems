package leetcode_problems.linked_list_leetcode_problems.linked_list_lc_non_nc_150;

import leetcode_problems.linked_list_leetcode_problems.ListNode;

public class LC2289_StepsToMakeArrayNonDecreasing {
    public int totalSteps(int[] nums) {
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
