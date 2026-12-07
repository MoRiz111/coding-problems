package leetcode_problems.binary_tree_leetcode_problems.binary_tree_lc_non_nc_150;

import java.util.ArrayDeque;
import java.util.Queue;

import leetcode_problems.binary_tree_leetcode_problems.TreeNode;

public class LC513_FindBottomLeftValueOfTree {
	/**
	 * BFS - Queue
	 * TC - O(N)
	 * SC - O(Width) - so in worst case - O(N)
	 */
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        TreeNode left;
        
        while (!queue.isEmpty()) {
        	int size = queue.size();
        	left = queue.peek();
        	
        	for (int i=0; i<size; i++) {
	        	TreeNode cur = queue.poll();
	        	
	        	if (cur.left != null) {
	        		queue.offer(cur.left);
	        	}
	        	
	        	if (cur.right != null) {
	        		queue.offer(cur.right);
	        	}
        	}
        }
        
        return left.val;
    }
}
