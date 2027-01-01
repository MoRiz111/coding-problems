package leetcode_problems.dp_leetcode_problems.dp_lc_nc_150;

import java.util.Arrays;

public class LC152_MaximumProductSubarray {
    public int maxProduct(int[] nums) {
        int max = nums[0];
        int size = nums.length;
        int[] forw = new int[size];
        int[] back = new int[size];
        
        Arrays.fill(forw, 1);
        Arrays.fill(back, 1);
        
        for (int i=0; i<size; i++) {
        	if (i == 0) {
        		forw[i] = nums[i];
                max = Math.max(max, forw[i]);
        	} else {
        		forw[i] = nums[i]*forw[i-1];
        		max = Math.max(max, forw[i]);
        	}
        }
        
        for (int i=size-1; i>=0; i--) {
        	if (i == size-1) {
        		back[i] = nums[i];
                max = Math.max(max, back[i]);
        	} else {
        		back[i] = nums[i]*back[i+1];
        		max = Math.max(max, back[i]);
        	}
        }
        
        return max;
    }
}
