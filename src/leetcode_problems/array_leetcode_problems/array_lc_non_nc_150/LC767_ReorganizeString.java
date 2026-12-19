package leetcode_problems.array_leetcode_problems.array_lc_non_nc_150;

public class LC767_ReorganizeString {
    public String reorganizeString(String s) {
    	if (s.length() == 1) {
    		return s;
    	}
    	
        int[] freq = new int[26];
        
        int max = 0;
        
        for (int i=0; i<s.length(); i++) {
        	char c = s.charAt(i);
        	
        	freq[c-'a']++;
        	max = Math.max(max, freq[c-'a']);
        }
        
        if (max > (s.length()+2)/2) {
        	return "";
        }
        
        for (int )
        
    }
}
