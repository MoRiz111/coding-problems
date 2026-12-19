package leetcode_problems.greedy_leetcode_problems.greed_lc_nc_150;

import java.util.Arrays;

public class LC1899_MergeTripletsToFormTargetTriplets {
	/**
	 * Greedy
	 * 
	 * TC - O(N)
	 * SC - O(3) -> O(1) 
	 */
	public boolean mergeTripletsEfficient(int[][] triplets, int[] target) {
		int[] prev = {0,0,0};
		
		for (int[] triplet : triplets) {
			if (!(triplet[0] > target[0] ||
					triplet[1] > target[1] ||
					triplet[2] > target[2])) {
				prev[0] = Math.max(prev[0], triplet[0]);
				prev[1] = Math.max(prev[1], triplet[1]);
				prev[2] = Math.max(prev[2], triplet[2]);
				
				if (Arrays.equals(prev, target)) {
					return true;
				}
			}
		}
		
		return false;
	}

	public boolean mergeTriplets(int[][] triplets, int[] target) {
    	int[] res = {0,0,0};
    	
    	for (int[] triplet: triplets) {
    		boolean consider = false;
    		int[] temp = res.clone();
    		
    		for (int i = 0; i<3; i++) {
    			if (triplet[i] == target[i]) {
    				consider = true;
    				temp[i] = target[i];
    			}
    			
    			if (triplet[i] > target[i]) {
    				consider = false;
    				break;
    			}
    		}
    		
    		if (consider) {
    			res = temp.clone();
    		}
    	}
    	
        return Arrays.equals(res, target);
    }
}
