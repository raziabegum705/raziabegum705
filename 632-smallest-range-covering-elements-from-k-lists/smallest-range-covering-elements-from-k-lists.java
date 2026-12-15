import java.util.*;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        // Min-Heap stores int[]: {value, listIndex, elementIndex}
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        int currentMax = Integer.MIN_VALUE;
        
        // 1. Put the first element of every list into the heap
        for (int i = 0; i < nums.size(); i++) {
            int val = nums.get(i).get(0);
            minHeap.offer(new int[]{val, i, 0});
            currentMax = Math.max(currentMax, val);
        }
        
        int rangeStart = 0;
        int rangeEnd = Integer.MAX_VALUE;
        
        // 2. Keep shrinking the range until one list runs out of elements
        while (minHeap.size() == nums.size()) {
            int[] curr = minHeap.poll();
            int currentMin = curr[0];
            int listIdx = curr[1];
            int elemIdx = curr[2];
            
            // Update the best range if [currentMin, currentMax] is smaller
            if (currentMax - currentMin < rangeEnd - rangeStart) {
                rangeStart = currentMin;
                rangeEnd = currentMax;
            }
            
            // Move forward in the list that had the minimum element
            if (elemIdx + 1 < nums.get(listIdx).size()) {
                int nextVal = nums.get(listIdx).get(elemIdx + 1);
                minHeap.offer(new int[]{nextVal, listIdx, elemIdx + 1});
                currentMax = Math.max(currentMax, nextVal);
            } else {
                // One list is exhausted; we can no longer cover all k lists
                break;
            }
        }
        
        return new int[]{rangeStart, rangeEnd};
    }
}