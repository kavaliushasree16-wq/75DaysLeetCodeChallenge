class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double winSum=0;
        for(int i=0;i<k;i++){
            winSum+=nums[i];
        }
        double maxAvg=winSum/k;
       

        for(int i=k;i<nums.length;i++){
            winSum+=nums[i];
            winSum-=nums[i-k];

            maxAvg=Math.max(maxAvg,winSum/k);   
                    

        }
        return maxAvg;
    }
}