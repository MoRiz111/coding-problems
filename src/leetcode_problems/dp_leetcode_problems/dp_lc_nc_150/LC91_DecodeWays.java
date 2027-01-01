package leetcode_problems.dp_leetcode_problems.dp_lc_nc_150;

public class LC91_DecodeWays {
    public int numDecodings(String s) {
        if (s.charAt(0)-'0' == 0) {
        	return 0;
        }
        
        int prev = 1;
        int cur = 1;
        
        for (int i=0; i<s.length(); i++) {
        	if (i<s.length()-1 && s.charAt(i+1)-'0' == 0) {
        		if (s.charAt(i)-'0' > 2) {
        			return 0;
        		} else {
        			cur = prev;
        			i = i+2;
        		}
        	} else {
        		if (i > 0) {
        			if (s.charAt(i-1)-'0' == 0 || s.charAt(i-1)-'0' > 2 || s.charAt(i)-'0' > 6) {
        				cur = prev;
        			} else {
	        			cur++;
	        			prev = cur;
        			}
        		}
        	}
        }
        
        return cur;
    }
}
