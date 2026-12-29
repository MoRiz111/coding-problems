package leetcode_problems.dp_leetcode_problems.dp_lc_nc_150;

public class LC70_ClimbingStairs {
	/**
	 * 1-D Dynamic Programming
	 * 
	 * TC - O(N)
	 * SC - O(1)
	 */
    public int climbStairs(int n) {
    	if (n == 1) {
    		return 1;
    	}
    	
    	int prev1 = 1;
    	int prev2 = 2;
        
        for (int i=2; i<n; i++) {
        	int temp = prev2;
        	prev2 = prev2 + prev1;
        	prev1 = temp;
        }
        
        return prev2;
    }
}
