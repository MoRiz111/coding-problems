package leetcode_problems.array_leetcode_problems.array_lc_non_nc_150;

import java.util.List;

public class LC120_Triangle {
	public int minimumTotal(List<List<Integer>> triangle) {
        int res = 0;
        int lastInd = 0;
        
        for (List<Integer> row: triangle) {
        	int min = Integer.MAX_VALUE;
        	
        	for (int i =lastInd; i<=lastInd+1; i++) {
        		int elt = row.get(i);

    			if (min > elt) {
    				min = elt;
    				lastInd = i;
    			}
        	}
        	
        	res+= min;
        }
        
        return res;
    }
}
