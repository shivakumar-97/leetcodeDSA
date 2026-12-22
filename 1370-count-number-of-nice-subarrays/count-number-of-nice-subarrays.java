class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atmost(nums,k)-atmost(nums,k-1);
    }
    private int atmost(int nums[], int k){
     if(k<0){
            return 0;
        }
        int n=nums.length;
        int l=0,r=0,sum=0,cnt=0;
        while(r<n){
            sum+=nums[r]%2;
            while(sum>k){
                sum=sum-nums[l]%2;
                l=l+1;
            }
            cnt=cnt+(r-l+1);
            r=r+1;

        }
         return cnt; 
    }
}