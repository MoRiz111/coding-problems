package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.List;

public class LC78_Subsets {
	/**
	 * Backtracking - DFS - Include / Exclude
	 *
	 * TC - O(N * 2^N) - 2^N subsets, each requiring O(N)
	 *      to copy into the result.
	 *
	 * SC - O(N) - Recursion stack + current list.
	 *
	 * Output Space - O(N * 2^N).
	 */
    public List<List<Integer>> subsets(int[] nums) {
    	List<List<Integer>> res = new ArrayList<>();
    	
    	backTracking(nums, 0, res, new ArrayList<>());
    	return res;
    }
    
    private void backTracking(int[] nums, int ind,
    		List<List<Integer>> res, List<Integer> cur) {
    	if (ind == nums.length) {
    		res.add(new ArrayList<>(cur));
    		return;
    	}
    	
    	int elt = nums[ind];
    	cur.add(elt);
    	
    	backTracking(nums, ind+1, res, cur);
    	
    	//clean up
    	cur.remove(cur.size()-1);
    	backTracking(nums, ind+1, res, cur);
    }
}
