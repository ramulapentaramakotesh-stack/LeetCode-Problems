class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double result = 0;
        int left = 0;
        int winLen = 0;
        long sum = 0;
        long maxSum = Long.MIN_VALUE;
        for(int right = 0;right<nums.length;right++) {
            winLen = right-left+1;
            sum += nums[right];

            if(winLen == k) {
                maxSum=Math.max(maxSum , sum);
                
                sum -= nums[left];
                left++;
            }
}
  result = maxSum/(double) k;
  return result;
        




        }
}
