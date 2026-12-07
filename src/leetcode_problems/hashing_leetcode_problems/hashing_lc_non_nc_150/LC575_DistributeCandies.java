package leetcode_problems.hashing_leetcode_problems.hashing_lc_non_nc_150;

import java.util.HashSet;
import java.util.Set;

public class LC575_DistributeCandies {
	/**
	 * HashSet
	 * TC - O(N)
	 * SC - O(N) [O(U) (U - unique type of candies), worst case - O(N)]
	 */
    public int distributeCandies(int[] candyType) {
        Set<Integer> candyTypes = new HashSet<>();
        int half = candyType.length/2;
        int count = 0;
        
        for (int candy: candyType) {
        	if (candyTypes.add(candy)) {
        		count++;
        		
        		if (count == half) {
        			return count;
        		}
        	}
        }
        
        return count;
    }
}
