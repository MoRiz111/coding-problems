package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Backtracking
 * TC - O(N.4^N) (4 is max. no. of char mapped to a digit, so 4^N combinations, 
 *                N - length of digits - as constructing every combination requires O(N) time)
 * SC - O(N^2) -  O(N) time for copying new StringBuilder object, and it is done for O(N) times, as they will be active in stack space
 *                O(N) - stack depth
 */
public class LC17_LetterCombinationOfAPhoneNumber {
    public List<String> letterCombinations_inefficient(String digits) {
    	List<String> res = new ArrayList<>();
    	Map<Character, char[]> digitsMap = new HashMap<>();
    	digitsMap.put('2', new char[]{'a','b','c'});
    	digitsMap.put('3', new char[]{'d','e','f'});
    	digitsMap.put('4', new char[]{'g','h','i'});
    	digitsMap.put('5', new char[]{'j','k','l'});
    	digitsMap.put('6', new char[]{'m','n','o'});
    	digitsMap.put('7', new char[]{'p','q','r', 's'});
    	digitsMap.put('8', new char[]{'t','u','v'});
    	digitsMap.put('9', new char[]{'w','x','y', 'z'});
    	
    	dfs(0, digits, new StringBuilder(), digitsMap, res);
    	return res;
    }
    
    private void dfs(int ind, String digits, StringBuilder cur, Map<Character, char[]> digitsMap, List<String> res) {
    	if (ind >= digits.length()) {
    		res.add(cur.toString());
    		return;
    	}
    	
    	char c = digits.charAt(ind);
    	char[] values = digitsMap.get(c);
    	
    	for (char value: values) {
    		dfs(ind+1, digits, new StringBuilder(cur).append(value), digitsMap, res);
    	}
    }
}
