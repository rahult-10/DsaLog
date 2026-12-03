// LC : 378 Kth Smallest Element in a Sorted Matrix
// GFG : Kth Smallest in Matrix
class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        PriorityQueue<int[]> minHeap = 
            new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        for(int i = 0; i < n; i++){
            minHeap.offer(new int[]{matrix[i][0], i, 0});
        }

        while(k > 1){
            int[] curr = minHeap.poll();
            int row = curr[1];
            int col = curr[2];
            if(col + 1 < n){
                minHeap.offer(new int[]{matrix[row][col+1], row, col+1});
            }
            k--;
        }
        return minHeap.peek()[0];
    }
}