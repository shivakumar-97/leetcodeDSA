class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int hash[]=new int [256];
        Arrays.fill(hash,-1);
        int left=0,right=0,maxlength=0;
        while(right<n){
            if(hash[s.charAt(left)]!=-1){
                 if (hash[s.charAt(right)] >= left) {
                    left = hash[s.charAt(right)] + 1;
                }
            }
            maxlength = Math.max(maxlength, right - left + 1);

            hash[s.charAt(right)] = right;

            right++;
        }
        
        return maxlength;
    }
}