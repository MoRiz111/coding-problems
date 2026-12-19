package leetcode_problems.array_leetcode_problems.array_lc_non_nc_150;

import java.util.ArrayList;
import java.util.List;

/**
 * Basic if-else
 * TC - O(N)
 * SC - O(1)
 */
public class LC412_FizzBuzz {
    public List<String> fizzBuzz(int n) {
    	List<String> res = new ArrayList<String>();
    	
    	for (int i = 1; i<n+1; i++) {
    		if (i % 3 == 0 && i % 5 == 0) {
    			res.add("FizzBuzz");
    		} else if (i % 3 == 0) {
    			res.add("Fizz");
    		}  else if (i % 5 == 0) {
    			res.add("Buzz");
    		} else {
    			res.add(Integer.toString(i));
    		}
    	}
    	
    	return res;
    }
}
