package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.List;

public class LC131_PalindromePartitioning {
	public List<List<String>> partition(String s) {
		List<List<String>> res = new ArrayList<>();
		
		dfs(s, 0, new ArrayList<>(), res);
		return res;
    }
	
	private void dfs(String s, int ind, List<String> curElts, List<List<String>> res) {
		if (ind == s.length()) {
			res.add(new ArrayList<>(curElts));
			return;
		}
		
		StringBuilder cur = new StringBuilder();
		
		for (int i=ind; i<s.length(); i++) {
			cur.append(s.charAt(i));
			
			if (isPalindrome(cur)) {
				curElts.add(cur.toString());
				dfs(s, i+1, curElts, res);
				curElts.remove(curElts.size()-1);
			}
		}
	}
	
	private boolean isPalindrome(StringBuilder s) {
		int l = 0;
		int r = s.length()-1;
		
		while (l < r) {
			if (s.charAt(l) == s.charAt(r)) {
				l++;
				r--;
			} else {
				return false;
			}
		}
		
		return true;
	}
}
