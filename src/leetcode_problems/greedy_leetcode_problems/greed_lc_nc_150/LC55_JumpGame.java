package leetcode_problems.greedy_leetcode_problems.greed_lc_nc_150;

/**
 * Greedy - reverse traversal
 * TC - O(N)
 * SC - O(1)
 * 
 * Tip (forward approach) : At every reachable index, update the farthest position you can reach; 
 * if the current index exceeds that boundary, return false.
 */
public class LC55_JumpGame {
    public boolean canJump(int[] nums) {
    	int len = nums.length;
    	int req = 0;
    	
    	if (len == 1) {
    		return true;
    	}
    	
    	for (int i=nums.length-2; i>=0; i--) {
    		req++;
    		
    		if (nums[i] >= req) {
    			req = 0;
    		}
    	}
    	
    	return (req == 0);
    }
    
    /**
     * Coding from start
     * 
     * Tip : At every reachable index, update the farthest position you can reach; 
     * if the current index exceeds that boundary, return false.
     */
    public boolean canJumpAlt(int[] nums) {
    	int len = nums.length;
    	int maxReach = 0;
    	
    	for (int i=0; i<len-1; i++) {
    		if (maxReach < i) {
    			return false;
    		}
    		
    		maxReach = Math.max(maxReach, i + nums[i]);
    		
    		if (maxReach >= len-1) {
    			return true;
    		}
    	}
    	
    	return maxReach >= len-1;
    }
}
