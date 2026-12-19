package leetcode_problems.sliding_window_leetcode_problems.sliding_window_lc_nc_150;

import java.util.HashMap;
import java.util.Map;

public class LC567_PermuatationInString {
	/**
	 * Approach: Sliding Window + Frequency Array (Hashing)
	 * TC - O(N * 26) = O(N)
	 * SC - O(26) = O(1)
	 * N - Length of s2
	 */
	public boolean checkInclusionMostEfficient(String s1, String s2) {
		if (s2.length() < s1.length()) {
			return false;
		}
		
		int[] freq1 = new int[26];
		int[] freq2 = new int[26];
		
		//getting frequency for s1 (along with s2)
		int i = 0;
		
		while (i < s1.length()) {
			freq1[s1.charAt(i)-'a']++;
			freq2[s2.charAt(i)-'a']++;
			i++;
		}
		
		//counter represents the no. of matched characters
		int counter = 0;
		
		for (int j=0; j<freq1.length; j++) {
			if (freq1[j] == freq2[j]) {
				counter++;
			}
		}
		
		if (counter == 26) {
			return true;
		}
		
		
		//getting remaining frequency of s2
		int l = 0;
		
		while (i < s2.length()) {
			if (counter == 26) {
				return true;
			}
			
			char c = s2.charAt(l);
			
			//if the counter for that char is already equal,
			//then remove it, as we are going to decrement it
			if (freq1[c-'a'] == freq2[c-'a']) {
				counter--;
			}
			
			freq2[c-'a']--;
			
			if (freq1[c-'a'] == freq2[c-'a']) {
				counter++;
			}
			
			c = s2.charAt(i);
			
			//if the counter for that char is already equal,
			//then remove it, as we are going to increment it
			if (freq1[c-'a'] == freq2[c-'a']) {
				counter--;
			}
			
			freq2[c-'a']++;

			if (freq1[c-'a'] == freq2[c-'a']) {
				counter++;
			}
			
			l++;
			i++;
		}
		
		return counter == 26;
	}
	
    public boolean checkInclusionWithArrayEqualityCheck(String s1, String s2) {
		if (s2.length() < s1.length()) {
			return false;
		}
		
		int[] freq1 = new int[26];
		int[] freq2 = new int[26];
		
		//getting frequency for s1 (along with s2)
		int i = 0;
		
		while (i < s1.length()) {
			freq1[s1.charAt(i)-'a']++;
			freq2[s2.charAt(i)-'a']++;
			i++;
		}
		
		//getting remaining frequency of s2
		int l = 0;
		
		while (i < s2.length()) {
			if (isBothArrayEqual(freq1, freq2)) {
				return true;
			}
			
			freq2[s2.charAt(l)-'a']--;
			l++;
			
			freq2[s2.charAt(i)-'a']++;
			i++;
		}
		
		return isBothArrayEqual(freq1, freq2);
    }
    
    //Instead of this, could just use : Arrays.equals(arr1, arr2)
	private boolean isBothArrayEqual(int[] arr1, int[] arr2) {
		if (arr1.length != arr2.length) {
			return false;
		}
		
		for (int i=0; i<arr1.length; i++) {
			if (arr1[i] != arr2[i]) {
				return false;
			}
		}
		
		return true;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
    public boolean checkInclusionInEfficient(String s1, String s2) {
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
