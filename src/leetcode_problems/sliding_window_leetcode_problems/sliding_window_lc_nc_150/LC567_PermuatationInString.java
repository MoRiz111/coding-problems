package leetcode_problems.sliding_window_leetcode_problems.sliding_window_lc_nc_150;

import java.util.HashMap;
import java.util.Map;

public class LC567_PermuatationInString {
    public boolean checkInclusion(String s1, String s2) {
    	if (s2.length() < s1.length()) {
    		return false;
    	}
    	
    	
        Map<Character, Integer> freq1 = new HashMap<>();
        int size = s1.length();
        int cur = size;
        
        
        for (int i=0; i<s1.length(); i++) {
        	char c = s1.charAt(i);
        	freq1.put(c, freq1.getOrDefault(c, 0)+1);
        }
        
        Map<Character, Integer> curFreq = freq1;
        int l = 0;
        int r = 0;
        
        while (r < s2.length()) {
        	char c = s2.charAt(r);
        	
        	if (curFreq.get(c) == null) {
        		while (l <= r) {
        			if (curFreq.get(c) != null) {
	        			curFreq.put(c, curFreq.get(c)+1);
	        			
	        			if ( curFreq.get(c) == 1) {
	        				cur++;
	        			}
        			}
        			l++;
        		}
        	} else if (curFreq.getOrDefault(c, 0) == 0) {
        		while (s2.charAt(l) != c) {
        			l++;
        			curFreq.put(c, curFreq.get(c)+1);
        			
        			if ( curFreq.get(c) == 1) {
        				cur++;
        			}
        		}
        		l++;
        	} else {
        		curFreq.put(c, curFreq.get(c)-1);
        		
        		if (curFreq.get(c) == 0) {
        			cur--;
            		
            		if (cur == 0) {
            			return true;
            		}
        		}
        		
        	}
        }
        
        return false;
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//    public boolean checkInclusion(String s1, String s2) {
//    	int[] s1Freq = new int[26];
//    	int[] s2Freq = new int[26];
//    	int req = 0;
//    	
//    	for (char c: s1.toCharArray()) {
//    		s1Freq[c-'a']++;
//    		
//    		if (s1Freq[c-'a'] == 1) {
//    			req++;
//    		}
//    	}
//    	
//    	int l=0;
//    	int r=0;
//    	
//    	while (r < s2.length()) {
//    		char c = s2.charAt(r);
//    		
//    		if (s1Freq[c-'a'] == 0 || s2Freq[c-'a'] > s1Freq[c-'a']) { //not present in s1, so move the left pointer
//    			while (l <= r) {
//    				if (c != s2.charAt(l)) {
//    					s2Freq[s2.charAt(l)-'a']--;
//    				}
//    				
//    				if (s2Freq[s2.charAt(l)-'a'] == s1Freq[s2.charAt(l)-'a']-1) {
//    					req++;
//    				}
//    				
//    				l++;
//    			}
//    		} else {
//    			s2Freq[c-'a']++;
//    			
//    			if (s2Freq[c-'a'] == s1Freq[c-'a']) {
//    				req--;
//    				
//    				if (req == 0) {
//    					return true;
//    				}
//    			}
//    		}
//    		
//    		r++;
//    	}
//    	
//        return false; //
//    }
}
