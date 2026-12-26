package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC39_CombinationSum {
	/**
	 * Backtracking - with for loop, as at every level, I have to visit all options
	 * 
	 * TC - O(N!)
	 * SC - O(N^2) - O(N) - for recursion depth * O(N) - new space created for storing curList as new array
	 */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
    	List<List<Integer>> res = new ArrayList<>();
    	
    	Arrays.sort(candidates);
    	backTrack(candidates, target, 0, new ArrayList<>(), 0, res);
    	return res;
    }
    
    private void backTrack(int[] candidates, int target, int ind,
    		List<Integer> curList, int sum, List<List<Integer>> res) {
    	if (sum == target) {
    		res.add(new ArrayList<>(curList));
    		return;
    	}
    	
    	for (int i=ind; i<candidates.length; i++) {
    		if (sum <= target) {
    			int elt = candidates[i];
    			curList.add(elt);
    			backTrack(candidates, target, i, curList, sum+elt, res);
    			curList.remove(curList.size()-1);
    		} else {
    			break; //early exit, if sum is going beyond target
    		}
    	}
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
    	List<List<Integer>> res = new ArrayList<>();
    	backtracking2(candidates, target, res, 0, 0, new ArrayList<>());
    	return res;
    }
    
    private void backtracking2(int[] candidates, int target, List<List<Integer>> res, int ind, int sum, List<Integer> curList) {
    	if (sum > target || ind >= candidates.length) {
    		return;
    	}
    	
    	if (sum == target) {
    		res.add(new ArrayList<>(curList));
    	}
    	
    	int cur = candidates[ind];
    	
    	for (int i=ind; i<candidates.length; i++) {
    		curList.add(cur);
    		
    		if (cur + sum <= target) {
	    		backtracking(candidates, target, res, ind, sum+cur, curList);
	    		curList.remove(curList.size()-1);
    		}
    		
    		backtracking(candidates, target, res, ind+1, sum+cur, curList);
    		
    		if (curList.size() > 0) {
    			curList.remove(curList.size()-1);
    		}
    	}
    }
}
