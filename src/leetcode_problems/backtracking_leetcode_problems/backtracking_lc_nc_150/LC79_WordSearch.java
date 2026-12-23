package leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150;

import java.util.HashSet;
import java.util.Set;

public class LC79_WordSearch {
    public boolean exist(char[][] board, String word) {
        for (int i=0; i<board.length; i++) {
    		for (int j=0; j<board[0].length; j++) {
    			if (board[i][j] == word.charAt(0)) {
    				if (backTrack(board, word, 0, i, j, new HashSet<String>())) {
                        return true;
                    }
    			}
    		}
    	}
    	
        return false;
    }
    
    private boolean backTrack(char[][] board, String word, int ind, 
    		int r, int c, Set<String> visited) {
    	if (ind == word.length()) {
    		return true;
    	}
    	
    	if (r < 0 || c < 0 || r >= board.length || c >= board[0].length || 
    			visited.contains(r + "," + c) || word.charAt(ind) != board[r][c]) {
    		return false;
    	}
    	
    	
    	
			visited.add(r + "," + c);
			boolean found = (
					backTrack(board, word, ind+1, r, c+1, visited) ||
					backTrack(board, word, ind+1, r, c-1, visited) ||
					backTrack(board, word, ind+1, r+1, c, visited) ||
					backTrack(board, word, ind+1, r-1, c, visited));
			visited.remove(r + "," + c);
			return found;
    }
}
