import java.util.Arrays;
import java.util.List;

import leetcode_problems.backtracking_leetcode_problems.backtracking_lc_nc_150.LC79_WordSearch;
import leetcode_problems.dp_leetcode_problems.dp_lc_nc_150.LC152_MaximumProductSubarray;
import leetcode_problems.dp_leetcode_problems.dp_lc_nc_150.LC91_DecodeWays;
import leetcode_problems.intervals_leetcode_problems.intervals_lc_nc_150.Interval;
import leetcode_problems.intervals_leetcode_problems.intervals_lc_nc_150.LC253_MeetingRooms2;

public class Main {
	public static void main(String[] args) {
		LC152_MaximumProductSubarray lc152 = new LC152_MaximumProductSubarray();
		int[] nums = {-2,0,-1};
		System.out.println(lc152.maxProduct(nums));
		
//		LC91_DecodeWays lc91 = new LC91_DecodeWays();
//		System.out.println(lc91.numDecodings("12"));
		
//		LC79_WordSearch lc79 = new LC79_WordSearch();
//		char[][] board = new char[][]{{'A','A','A','A','A','A'}, {'A','A','A','A','A','A'}, {'A','A','A','A','A','A'},
//			{'A','A','A','A','A','A'}, {'A','A','A','A','A','A'}, {'A','A','A','A','A','A'}
//		};
//		String word = "AAAAAAAAAAAAAAB";
//		System.out.println(lc79.exist(board, word));
		
//		String[] tree = {"1","2", "3", "4", "N", "7", "N"};
//		TreeNode root = UtilClass.convertArrayToBinaryTree(tree);
//		System.out.println(root);
		
//		LC424_LongestRepeatingCharacterReplacement lc424 = new LC424_LongestRepeatingCharacterReplacement();
//		System.out.println(lc424.characterReplacement("ABCDE", 1));
		
//		LC567_PermuatationInString lc567 = new LC567_PermuatationInString();
//		System.out.println(lc567.checkInclusionMostEfficient("abc", "bbbca"));
		
//		RemoveAllOccuranceOfAValueAndAppendAnotherInLinkedList pay1 = 
//				new RemoveAllOccuranceOfAValueAndAppendAnotherInLinkedList();
//		List<Integer> nums = Arrays.asList(6,0,6); //1,2,6,3,4,5,6
//		int removeVal = 6;
//		int addVal = 7;
//		ListNode res = pay1.removeAllOccuranceOfAValueAndAppendAnotherInLinkedList(nums, removeVal, addVal);
//		System.out.println(UtilClass.getListFromlinkedList(res));
		
//		MinCostToConnectRopes mcr = new MinCostToConnectRopes();
//		int[] ropes = {4,3,2,6};
//		System.out.println(mcr.minCost(ropes));
		
//		String[] treeArr = {"1","2","N","N","3","4","N","N","5","N","N"};
//		TreeNode root = UtilClass.convertArrayToBinaryTree(treeArr);
//		System.out.println(root);
//		System.out.println(UtilClass.convertBinaryTreeToArray(root));
		
//		LC424_LongestRepeatingCharacterReplacement lc424 = new LC424_LongestRepeatingCharacterReplacement();
//		System.out.println(lc424.characterReplacement("AAAB", 0));
		
//		LC153_FindMinimumInRotatedSortedArray lc153 = new LC153_FindMinimumInRotatedSortedArray();
//		int[] nums = {2,3,4,5,1};
//		System.out.println(lc153.findMin(nums));
		
//		LC846_HandOfStraights lc846 = new LC846_HandOfStraights();
//		int[] hand = {1,2,3,6,2,3,4,7,8};
//		System.out.println(lc846.isNStraightHand(hand, 3));
		
//		LC253_MeetingRooms2 lc253 = new LC253_MeetingRooms2();
//		List<Interval> intervals = Arrays.asList(new Interval(0,30), new Interval(5,10), new Interval(15,20));
//		System.out.println(lc253.minMeetingRoomsEfficient(intervals));
		
//		LC297_SerializeAndDeserializeBinaryTree lc297 = new LC297_SerializeAndDeserializeBinaryTree();
//		System.out.println(lc297.serialize(null));
		
//		LC36_ValidSudoku lc36 = new LC36_ValidSudoku();
//		char[][] board = new char[][] {
//		    {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
//		    {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
//		    {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
//		    {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
//		    {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
//		    {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
//		    {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
//		    {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
//		    {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
//		};
//		System.out.println(lc36.isValidSudoku(board));
		
//		LC1899_MergeTripletsToFormTargetTriplets lc1899 = new LC1899_MergeTripletsToFormTargetTriplets();
//		
//		System.out.println(lc1899.mergeTriplets(new int[][]{{3, 1, 7}, {1, 5, 10}}, new int[]{3, 5, 7}));
		
//		LC271_EncodeAndDecodeStrings lc271 = new LC271_EncodeAndDecodeStrings();
//		String encoded = lc271.encode(Arrays.asList("eat","tea","tan","ate","nat","bat"));
//		System.out.println("Encoded : " + encoded + "\nDecoded : " + lc271.decode(encoded));
		
		
//		LC49_GroupAnagrams lc49 = new LC49_GroupAnagrams();
//		System.out.println(lc49.groupAnagrams(new String[] {"eat","tea","tan","ate","nat","bat"}));
		
//		LC981_TimeBasedKeyValueStore lc981 = new LC981_TimeBasedKeyValueStore();
//		lc981.set("foo", "bar", 1);
//		lc981.set("foo", "bar2", 2);
//		lc981.set("goo", "car", 3);
//		System.out.println("Res : " + lc981.get("foo", 1));
		
//		LC567_PermuatationInString lc567 = new LC567_PermuatationInString();
//		System.out.println(lc567.checkInclusion("hello", "ooolleoooleh"));
		
//		LC295_FindMedianFromDataStream lc295 = new LC295_FindMedianFromDataStream();
//		lc295.addNum(1);
//		lc295.addNum(2);
//		System.out.println(lc295.findMedian());
//		lc295.addNum(3);
//		System.out.println(lc295.findMedian());
		
//		LC239_SlidingWindowMaximum lc239 = new LC239_SlidingWindowMaximum();
		//int nums[] = {1,3,1,2,0,5};
		//int k = 3;
		//System.out.println(lc239.maxSlidingWindow(nums, k));
		
//		LC215_KthLargestElementInArray lc215 = new LC215_KthLargestElementInArray();
		//int nums[] = {3,2,1,5,6,4,8,7,10,9}; //{3,2,1,5,6,4};
		//int k = 2;
		//System.out.println(lc215.findKthLargest(nums, k));
		
		
//		LC875_KokoEatingBananas lc875 = new LC875_KokoEatingBananas();
//		int[] piles = {312884470};
//		int h = 968709470;
//		System.out.println("Res - " + lc875.minEatingSpeed(piles, h));
	}

}
