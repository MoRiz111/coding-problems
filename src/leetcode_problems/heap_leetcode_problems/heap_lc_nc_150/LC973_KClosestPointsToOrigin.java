package leetcode_problems.heap_leetcode_problems.heap_lc_nc_150;

import java.util.PriorityQueue;


public class LC973_KClosestPointsToOrigin {
	/**
	 * Max. Heap
	 * TC - O(NlogK)
	 * SC - O(K)
	 */
	public int[][] kClosestHeap(int[][] points, int k) {
		//SC - O(K)
		PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> Integer.compare(b[1], a[1]));
		int[][] res = new int[k][2];
		
		//TC - O(N)
		for (int i=0; i<points.length; i++) {
			int[] curPoint = points[i];
			int dis = curPoint[0]*curPoint[0] + curPoint[1]*curPoint[1];
			
			//TC - O(logK)
			maxHeap.offer(new int[] {i, dis});
			
			if (maxHeap.size() > k) {
				maxHeap.poll();
			}
		}
		
		int i = 0;
		
		while (maxHeap.size() > 0) {
			int[] cur = maxHeap.poll();
			
			res[i] = points[cur[0]];
			i++;
		}
		
		return res;
	}
	
	/**
	 * QuickSelect
	 * TC - O(N) - average case, O(N^2) - worst case (when partitions repeatedly eliminate only 1 element)
	 * SC - O(N)
	 */
	public int[][] kClosestQuickSelect(int[][] points, int k) {
		int target = k-1;
		int l = 0;
		int r = points.length-1;
		int size = points.length;
		int[][] distances = new int[size][2];
		int[][] res = new int[k][2];
		
		for (int i=0; i<points.length; i++) {
			int[] cur = points[i];
			int dis = cur[0]*cur[0] + cur[1]*cur[1];
			
			distances[i] = new int[]{i,dis};
		}
		
		while (l < r) {
			int pivot = getPivotIndexFromQuickSelect(distances, target, l, r);
			
			if (pivot == target) {
				for (int i=0; i<k; i++) {
					res[i] = points[distances[i][0]];
				}
				break;
			} else if (target < pivot) {
				r = pivot-1;
			} else {
				l = pivot+1;
			}
		}
		
		return res;
	}
	
	private int getPivotIndexFromQuickSelect(int[][] distances, int target, int l, int r) {
		int p = r;
		int i = l;
		
		for (int j=i; j<r; j++) {
			if (distances[j][1] < distances[p][1]) {
				swap(distances, j, i);
				i++;
			}
		}
		
		swap(distances, p, i);
		return i;
	}
	
	private void swap(int[][] distances, int ind1, int ind2) {
		int[] temp = distances[ind1];
		distances[ind1] = distances[ind2];
		distances[ind2] = temp;
	}
}
