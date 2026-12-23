class Solution {
    public long appealSum(String s) {
        int n=s.length();
        HashMap<Character,Integer>map=new HashMap<>();
        long ans=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int prev=map.getOrDefault(ch,-1);
            long contri=(long)(i-prev)*(n-i);
            ans+=contri;
            map.put(ch,i);


        }
        return ans;
        
    }
}