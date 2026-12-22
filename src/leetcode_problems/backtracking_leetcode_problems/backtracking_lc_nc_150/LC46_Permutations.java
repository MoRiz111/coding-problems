package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LC46_Permutations {
	/**
	 * Backtracking - DFS with HashSet
	 *
	 * TC - O(N * N!) - N! permutations, each requiring O(N)
	 *      to copy into the result.
	 *
	 * SC - O(N) - Recursion stack + current list + HashSet.
	 *
	 * Output Space - O(N * N!)
	 */
    public List<List<Integer>> permute(int[] nums) {
    	List<List<Integer>> res = new ArrayList<>();
    	Set<Integer> set = new HashSet<>();
    	
    	backTracking(nums, new ArrayList<>(), res, set);
    	return res;
    }
    
    private void backTracking(int[] nums, List<Integer> cur, List<List<Integer>> res, Set<Integer> set) {
    	if (cur.size() == nums.length) {
    		res.add(new ArrayList<>(cur));
    		return;
    	}
    	
    	for (int i=0; i<nums.length; i++) {
    		int elt = nums[i];
    		
    		if (!set.contains(elt)) {
    			set.add(elt);
    			cur.add(elt);
    			backTracking(nums, cur, res, set);
    			set.remove(elt);
    			cur.remove(cur.size()-1);
    		}
    	}
    }
}
