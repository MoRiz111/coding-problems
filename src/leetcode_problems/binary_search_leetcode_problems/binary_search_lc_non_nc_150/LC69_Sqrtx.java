package leetcode_problems.binary_search_leetcode_problems.binary_search_lc_non_nc_150;

public class LC69_Sqrtx {
    public int mySqrt(int x) {
        int l = 0;
        int r = x;
        int res = 0;
        
        while (l <= r) {
        	int m = l + (r-l)/2;
        	
        	if (m*m <= x) {
        		res = Math.max(res, m);
        		l = m+1;
        	} else {
        		r = m;
        	}
        }
        
        return res;
    }
}
