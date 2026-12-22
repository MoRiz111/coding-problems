package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LC40_CombinationSum2 {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
    	Arrays.sort(candidates);
    	Set<List<Integer>> res = new HashSet<>();
    	backtracking(candidates, target, 0, 0, new ArrayList<>(), res);
    	
    	return new ArrayList<>(res);
        
    }
    
    private void backtracking(int[] candidates, int target, int ind, int sum, List<Integer> curList, Set<List<Integer>> res) {
    	if (sum == target) {
    		res.add(new ArrayList<>(curList));
    		//return should be added here
    	}
    	
    	if (sum > target || ind >= candidates.length) {
    		return;
    	}
    	
    	int cur = candidates[ind];
    	
    	if (sum + cur <= target) {
	    	curList.add(cur);
	    	backtracking(candidates, target, ind+1, sum+cur, curList, res);
	    	curList.remove(curList.size()-1);
    	}
    	
    	backtracking(candidates, target, ind+1, sum, curList, res);
    }
}
