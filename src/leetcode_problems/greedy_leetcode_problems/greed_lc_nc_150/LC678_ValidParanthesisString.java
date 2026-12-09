package leetcode_problems.greedy_leetcode_problems.greed_lc_nc_150;

public class LC678_ValidParanthesisString {
	/**
	 * Greedy - Range Tracking
	 * TC - O(N)
	 * SC - O(1)
	 */
    public boolean checkValidString(String s) {
        int leastUnmatched = 0;
        int mostUnmatched = 0;
        
        for (int i = 0; i < s.length(); i++) { //s.toCharArray() - creates an array of size - N, so SC will be O(N)
        	char c = s.charAt(i);
        	
        	if (c == '(') {
        		leastUnmatched++;
        		mostUnmatched++;
        	} else if (c == ')') {
        		leastUnmatched--;
        		mostUnmatched--;
        	} else {
        		leastUnmatched--;
        		mostUnmatched++;
        	}
        	
        	//exit, as no. of ')' is more than no. of '('
        	// Even the maximum possible number of unmatched '(' is negative
        	if (mostUnmatched < 0) {
    			return false;
    		}
    		
    		leastUnmatched = Math.max(leastUnmatched, 0);
        }
        
        return (leastUnmatched == 0);
    }

    /**
     * My try, completely wrong
     */
    public boolean checkValidStringWrong(String s) {
       int[] freq = new int[2];
       int star = 0;
       
       for (char c: s.toCharArray()) {
    	   if (c == '(') {
    		   freq[0]++;
    	   } else if (c == ')') {
    		   freq[1]++;
    		   
    		   if (freq[1] > freq[0]) {
    			   if (freq[1]-freq[0] > star) {
    				   return false;
    			   }
    		   }
    	   } else {
    		   star++;
    	   }
       }
       
       return (Math.abs(freq[1]-freq[0])<= star);
    }
}
