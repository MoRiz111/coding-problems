package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.List;

public class LC22_GenerateParanthesis {
	/**
	 * Backtracking - DFS
	 * TC - O(N.4^N) - N.2^2N - Upper bound considering - 2 choices for every 2.N positions
	 * SC - O(N) - Recursion stack - O(2N) + StringBuilder - O(2N) -> O(4N) -> O(N)
	 */
    public List<String> generateParenthesis(int n) {
    	List<String> res = new ArrayList<>();
    	dfs(new StringBuilder(), 0, 0, n, res);
    	return res;
    	
    }
    
    private void dfs(StringBuilder cur, int open, int close, int n, List<String> res) {
    	if (open == n && close == n) {
    		res.add(cur.toString());
    		return;
    	}
    	
    	if (open < n) {
	    	dfs(cur.append('('), open+1, close, n, res);
	    	cur.deleteCharAt(cur.length()-1);
    	}
    	
    	if (close < open) {
	    	dfs(cur.append(')'), open, close+1, n, res);
	    	cur.deleteCharAt(cur.length()-1);
    	}
    }
}
