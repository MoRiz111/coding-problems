package leetcode_problems.binary_tree_leetcode_problems.binary_tree_lc_non_nc_150;

import leetcode_problems.binary_tree_leetcode_problems.TreeNode;

public class LC236_LowestCommonAncestorOfBinaryTree {
	/**
	 * Recursive DFS - Post-order traversal
	 * TC - O(N)
	 * SC - O(H) -> O(logN) (as height = logN for balanced binary tree),
	 *              but for worst case skewed tree - SC - O(N)
	 */
	public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
		if (root == null) {
			return null;
		}
		
		/*
		  If root's value == p/q's value, return it,
		  as even if p/q's subtree contains the other value,
		  the current root is going to be the LCA
		*/
		if (root.val == p.val || root.val == q.val) {
			return root;
		}
		
		TreeNode left = lowestCommonAncestor(root.left, p, q);
		TreeNode right = lowestCommonAncestor(root.right, p, q);
		
		/*
		  If both left and right subtree contains the value of p & q,
		  then the current root divides p & q, hence it is the LCA
		*/
		if (left != null && right != null) {
			return root;
		}
		
		/*
		  If left/right is null, no value is present,
		  hence we return the non-null value, or null in case both are null
		*/
		return left != null ? left : right;
	}
}
