package util;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import leetcode_problems.binary_tree_leetcode_problems.TreeNode;
import leetcode_problems.linked_list_leetcode_problems.ListNode;

public class UtilClass {
	public static TreeNode convertArrayToBinaryTree(String[] input) {
		
	}
	
	public static List<Integer> convertBinaryTreeToArray(TreeNode root) {
		List<Integer> res = new ArrayList<>();
		
		if (root == null) {
			return res;
		}
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.offer(root);
		
		while (!queue.isEmpty()) {
			for (int i=0; i<queue.size(); i++) {
				TreeNode cur = queue.poll();
				
				if (cur != null) {
					res.add(cur.val);
					
					queue.add(cur.left);
					queue.add(cur.right);
				} else {
					res.add(null);
				}
			}
		}
		
		while (!res.isEmpty() && res.get(res.size()-1) == null) {
			res.remove(res.size()-1);
		}
		
		return res;
	}
	
	public static List<Integer> getListFromlinkedList(ListNode cur) {
		List<Integer> res = new ArrayList<>();
		
		while (cur != null) {
			res.add(cur.val);
			cur = cur.next;
		}
		
		return res;
	}

//	public TreeNode convertArrayToBinaryTreeIterative(Integer[] input) {
//		int len = input.length;
//		
//		if (len == 0) {
//			return null;
//		}
//		
//		TreeNode root = new TreeNode(input[0]);
//		
//		int i = 0;
//		
//		
//		while (i < len) {
//			TreeNode cur = root;
//			Integer left = (i+1) < len ? input[i+1] : null;
//			Integer right = (i+2) < len ? input[i+2] : null;
//			
//		}
//		
//		return null;
//	}
//	
//	public TreeNode convertArrayToBinaryTreeRecursive(Integer[] input) {
//		int len = input.length;
//		
//		if (len == 0) {
//			return null;
//		}
//		
//		return helper(input, len, 0);
//	}
//	
//	TreeNode helper(Integer[] input, int len, int i) {
//		if (i >= len || input[i] == null) {
//			return null;
//		}
//		
//		TreeNode root = new TreeNode(input[i]);
//		root.left = helper(input, len, 2*i+1);
//		root.right = helper(input, len, 2*i+2);
//		
//		return root;
//	}
}
