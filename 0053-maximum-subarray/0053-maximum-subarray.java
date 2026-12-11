
class Solution {
    public int maxSubArray(int[] nums) {
        // Start with the smallest possible value or first element
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for (int num : nums) {
            currSum += num;
            
            // Update the global maximum found so far
            maxSum = Math.max(maxSum, currSum);
            
            // If the current prefix is negative, discard it
            if (currSum < 0) {
                currSum = 0;
            }
        }
        
        return maxSum;        
    }
}
