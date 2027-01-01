package leetcode_problems.dp_leetcode_problems.dp_lc_nc_150;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LC139_WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>();
        
        for (String word: wordDict) {
        	set.add(word);
        }
        
        int start = 0;
        int end = 0;
        
        for (end=0; end<s.length(); end++) {
        	if (set.contains(s.substring(start, end+1))) {
        		start = end+1;
        	}
        }
        
        return (start == end);
    }
}
