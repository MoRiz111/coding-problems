package leetcode_problems.binary_tree_leetcode_problems.binary_tree_lc_non_nc_150;

import java.util.ArrayList;
import java.util.List;

import leetcode_problems.binary_tree_leetcode_problems.TreeNode;

public class LC144_BinaryTreePreoderTraversal {
	/**
	 * Recursive - DFS
	 * TC - O(N)
	 * SC - O(H) -> O(logN) (as height = logN for balanced binary tree),
	 *              but for worst case skewed tree - SC - O(N)
	 */
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<Integer>();
        dfs(root, res);
        
        return res;
    }
    
    private void dfs(TreeNode root, List<Integer> res) {
    	if (root == null) {
    		return;
    	}
    	
    	res.add(root.val);
    	dfs(root.left, res);
    	dfs(root.right, res);
    }
}
