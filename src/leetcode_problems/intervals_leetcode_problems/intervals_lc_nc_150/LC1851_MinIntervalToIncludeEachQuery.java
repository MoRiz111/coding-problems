package leetcode_problems.intervals_leetcode_problems.intervals_lc_nc_150;

import java.util.HashMap;
import java.util.Map;

public class LC1851_MinIntervalToIncludeEachQuery {
    public int[] minInterval(int[][] intervals, int[] queries) {
    	int[] res = new int[queries.length];
    	Map<Integer, Integer> queriesMap = new HashMap<>();
    	
    	for (int query : queries) {
    		queriesMap.put(query, -1);
    	}
    	
		for (int j=0; j<intervals.length; j++) {
			int[] interval = intervals[j];
			int size = interval[1]-interval[0]+1;
			
			for (int i=interval[0]; i<interval[1]+1; i++) {
				if (queriesMap.containsKey(i)) {
					if (queriesMap.get(i) == -1) {
						queriesMap.put(i, size);
					} else {
						queriesMap.put(i, Math.min(queriesMap.get(i), size));
					}
				}
			}
		}
    		
    	for (int i=0; i<queries.length; i++) {
    		res[i] = queriesMap.get(queries[i]);
    	}
    	
    	return res;
    }
}
