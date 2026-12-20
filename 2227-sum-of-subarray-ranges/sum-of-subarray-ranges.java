class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;

        long  sum=0;
        // int largest=0;
        // int smallest=0;
        for(int i=0;i<n;i++){
            long  largest=nums[i];
             long  smallest=nums[i];
             for(int j=i;j<n;j++){
                largest=Math.max(largest,nums[j]);
                smallest=Math.min(smallest,nums[j]);
                sum+=largest-smallest;     
             }
        }
        return sum;
        
    }
}