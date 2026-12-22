class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atmost(nums,goal)-atmost(nums,goal-1);
    }
    private int atmost(int nums[], int goal){
     if(goal<0){
            return 0;
        }
        int n=nums.length;
        int l=0,r=0,sum=0,cnt=0;
        while(r<n){
            sum+=nums[r];
            while(sum>goal){
                sum=sum-nums[l];
                l=l+1;
            }
            cnt=cnt+(r-l+1);
            r=r+1;

        }
         return cnt;
    }
}