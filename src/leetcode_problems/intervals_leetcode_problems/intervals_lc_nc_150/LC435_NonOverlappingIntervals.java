package leetcode_problems.intervals_leetcode_problems.intervals_lc_nc_150;

import java.util.Arrays;
import java.util.Comparator;

public class LC435_NonOverlappingIntervals {
	/**
	 * Sorting - based on start time + Greedy
	 * 
	 * TC - O(N.logN) - sorting
	 * SC - O(N) - sorting
	 */
    public int eraseOverlapIntervals(int[][] intervals) {
    	int res = 0;
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        int prevEnd = intervals[0][1];
        
        for (int i = 1; i<intervals.length; i++) {
        	int[] interval = intervals[i];
        	
        	if (interval[0] < prevEnd) {
        		res++;
        		prevEnd = Math.min(prevEnd, interval[1]);
        	} else {
        		prevEnd = interval[1];
        	}
        }
        
        return res;
    	
    }

    
	public int eraseOverlapIntervalsComplicated(int[][] intervals) {
		if (intervals.length == 1) {
			return 0;
		}

		Arrays.sort(intervals,
			    Comparator.comparingInt((int[] a) -> a[1])
			              .thenComparing(Comparator.comparingInt((int[] a) -> a[0]).reversed())
			);
		
		int res = 0;
		//int lastStart = intervals[0][0];
		int lastEnd = intervals[0][1];
		
		for (int i=1; i<intervals.length; i++) {
			int[] interval = intervals[i];
			int start = interval[0];
			int end = interval[1];
			
			if (end < lastEnd || start < lastEnd) {
				res++;
			} else {
				lastEnd = end;
			}
		}
		
		return res;
    }
}
