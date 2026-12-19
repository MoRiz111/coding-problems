package non_leetcode_problems.linked_list_non_leetcode_problems;

import java.util.List;

import leetcode_problems.linked_list_leetcode_problems.ListNode;

/**
 * PayPal Interview – Linked List Manipulation (DSA)
 *
 * Problem Statement:
 *
 * You are given a list of integers and two integer values:
 * removeVal and addVal.
 *
 * Perform the following operations:
 *
 * 1. Construct a singly linked list using the given list of integers,
 *    preserving their original order.
 *
 * 2. Remove ALL occurrences of removeVal from the linked list.
 *
 * 3. Append a new node containing addVal at the END of the
 *    modified linked list.
 *
 * 4. Return the head of the resulting linked list.
 *
 * Important:
 * - Remove every occurrence of removeVal, not just the first one.
 * - Insertion must happen AFTER removing all occurrences.
 * - If all original nodes are removed, the resulting linked list
 *   should contain only the newly inserted node.
 * - If the input list is empty, return a linked list containing
 *   only addVal.
 *
 * Example 1:
 *
 * Input:
 * values = [1, 2, 6, 3, 4, 5, 6]
 * removeVal = 6
 * addVal = 7
 *
 * Output:
 * 1 -> 2 -> 3 -> 4 -> 5 -> 7
 *
 * Example 2:
 *
 * Input:
 * values = [7, 7, 7]
 * removeVal = 7
 * addVal = 1
 *
 * Output:
 * 1
 *
 * Example 3:
 *
 * Input:
 * values = []
 * removeVal = 3
 * addVal = 5
 *
 * Output:
 * 5
 *
 * Constraints:
 * - The input list can be empty.
 * - The list can contain duplicate values.
 * - All nodes containing removeVal must be deleted.
 *
 * Expected Complexity:
 * Time Complexity: O(N)
 * Auxiliary Space Complexity: O(1)
 * (Excluding the space required to construct the linked list.)
 *
 * Note:
 * This is a reconstructed practice statement based on a
 * candidate-reported PayPal interview question, not a verified
 * verbatim statement from the interviewer.
 */
public class RemoveAllOccuranceOfAValueAndAppendAnotherInLinkedList {
	/**
	 * TC - O(N)
	 * SC - O(1)
	 */
	public ListNode removeAllOccuranceOfAValueAndAppendAnotherInLinkedList(
			List<Integer> values, int removeVal, int addVal) {
		ListNode dummy = new ListNode(0);
		
		//constructing the Linked List
		ListNode prev = dummy;
		
		for (int val: values) {
			ListNode cur = new ListNode(val);
			
			prev.next = cur;
			prev = cur;
		}
		
		//removing the given val
		prev = dummy;
		ListNode cur = prev.next;
		
		while (cur != null) {
			if (cur.val == removeVal) {
				prev.next = cur.next;
				cur = cur.next;
				continue;
			}
			
			prev = cur;
			cur = cur.next;
		}
		
		//add the value at last
		prev.next = new ListNode(addVal);
		
		return dummy.next;
	}
}
