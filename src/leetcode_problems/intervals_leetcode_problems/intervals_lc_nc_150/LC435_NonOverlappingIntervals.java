package leetcode_problems.intervals_leetcode_problems.intervals_lc_nc_150;

import java.util.Arrays;
import java.util.Comparator;

public class LC435_NonOverlappingIntervals {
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
