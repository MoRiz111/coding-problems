package leetcode_problems.binary_search_leetcode_problems.binary_search_lc_non_nc_150;

public class LC278_FirstBadVersion {
    public int firstBadVersion(int n) {
        int l = 1;
        int r = n;
        int res = n;
        
        while (l <= r) {
        	int m = (l+r)/2;
        	
        	if (isBadVersion(m)) {
        		if (m > res) {
        			return res;
        		}
        		
        		res = m;
        		r = m-1;
        	} else {
        		l = m+1;
        	}
        }
        
        return res;
    }
    
    private boolean isBadVersion(int version) {
    	if (version > 4) {
    		return true;
    	}
    	
    	return false;
    }
}
