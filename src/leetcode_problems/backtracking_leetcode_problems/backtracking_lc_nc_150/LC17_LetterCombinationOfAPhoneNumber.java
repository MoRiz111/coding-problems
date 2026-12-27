package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LC17_LetterCombinationOfAPhoneNumber {

	/**
	 * Backtracking
	 *
	 * TC - O(N * 4^N) (4 is max. no. of characters mapped to a digit,
	 *                  so 4^N combinations; N - length of digits,
	 *                  as constructing every combination (str.toString())
	 *                  requires O(N) time)
	 *
	 * SC - O(N) - O(N) for recursion stack + O(N) for the shared
	 *             StringBuilder + O(N) for the String created by
	 *             str.toString() at a leaf node.
	 *             These coexist at peak, so auxiliary space is O(N).
	 *
	 * Output Space - O(N * 4^N) - At most 4^N result Strings,
	 *                each requiring O(N) space.
	 */
    public List<String> letterCombinations(String digits) {
    	List<String> res = new ArrayList<>();
    	
    	if (digits.isEmpty()) {
            return res;
        }
    	
    	StringBuilder str = new StringBuilder();
    	Map<Character, char[]> digitsMap = new HashMap<>();
    	
    	digitsMap.put('2', new char[]{'a','b','c'});
    	digitsMap.put('3', new char[]{'d','e','f'});
    	digitsMap.put('4', new char[]{'g','h','i'});
    	digitsMap.put('5', new char[]{'j','k','l'});
    	digitsMap.put('6', new char[]{'m','n','o'});
    	digitsMap.put('7', new char[]{'p','q','r', 's'});
    	digitsMap.put('8', new char[]{'t','u','v'});
    	digitsMap.put('9', new char[]{'w','x','y', 'z'});
    	
    	backTrack(digits, 0, digitsMap, str, res);
    	return res;
    }
	
	private void backTrack(String digits, int ind, 
			Map<Character, char[]> digitsMap, StringBuilder str, List<String> res) {
		if (ind == digits.length()) {
			res.add(str.toString());
			return;
		}
		
		
		char[] chars = digitsMap.get(digits.charAt(ind));
		
		for (char c: chars) {
			str.append(c);
			backTrack(digits, ind+1, digitsMap, str, res);
			str.deleteCharAt(str.length()-1);
		}
	}

	
    public List<String> letterCombinations_inefficient2(String digits) {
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
    	
    	dfs2(0, digits, new StringBuilder(), digitsMap, res);
    	return res;
    }
    
    private void dfs2(int ind, String digits, StringBuilder cur, Map<Character, char[]> digitsMap, List<String> res) {
    	if (ind >= digits.length()) {
    		res.add(cur.toString());
    		return;
    	}
    	
    	char c = digits.charAt(ind);
    	char[] values = digitsMap.get(c);
    	
    	for (char value: values) {
    		//this new StringBuilder is not required every time, 
    		//this makes SC - O(N^2)
    		dfs2(ind+1, digits, new StringBuilder(cur).append(value), digitsMap, res);
    	}
    }
}
