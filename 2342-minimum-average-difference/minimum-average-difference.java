class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Calculate total sum using long to avoid overflow
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = -1;
        
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            // Average of the first i + 1 elements
            long leftAvg = leftSum / (i + 1);
            
            // Average of the last n - i - 1 elements (0 if none remain)
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);
            
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }
        
        return minIndex;
    }
}
