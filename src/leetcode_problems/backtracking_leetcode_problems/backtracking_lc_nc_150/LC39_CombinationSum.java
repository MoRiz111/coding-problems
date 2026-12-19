package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.List;

public class LC39_CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
    	List<List<Integer>> res = new ArrayList<>();
    	backtracking(candidates, target, res, 0, 0, new ArrayList<>());
    	return res;
    }
    
    private void backtracking(int[] candidates, int target, List<List<Integer>> res, int ind, int sum, List<Integer> curList) {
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
