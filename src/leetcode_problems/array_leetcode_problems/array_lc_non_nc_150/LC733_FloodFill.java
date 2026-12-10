package leetcode_problems.array_leetcode_problems.array_lc_non_nc_150;

public class LC733_FloodFill {
	/**
	 * DFS
	 * TC - O(M.N)
	 * SC - O(M.N) - recursion stack
	 */
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int ogColor = image[sr][sc];
        
        //this avoids if the target is already colored
        if (image[sr][sc] == color) {
        	return image;
        }
        
        recursion(sr,sc,image,ogColor,color);
        return image;
    }
    
    private void recursion(int r, int c, int[][] image, int ogColor, int color) {
    	if (r < 0 || c < 0 || 
    			r >= image.length || c >= image[0].length || 
    			image[r][c] == color || image[r][c] != ogColor) {
    		return;
    	}
    	
    	image[r][c] = color;
    	
    	recursion(r-1, c, image, ogColor, color);
    	recursion(r, c-1, image, ogColor, color);
    	recursion(r+1, c, image, ogColor, color);
    	recursion(r, c+1, image, ogColor, color);
    }
}
