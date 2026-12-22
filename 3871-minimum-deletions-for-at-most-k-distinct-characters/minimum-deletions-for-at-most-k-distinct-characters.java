class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
       // HashMap<Character,Integer>map=new HashMap<>();
        int freq[]=new int [26];

        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                list.add(freq[i]);
            }   
        }
        Collections.sort(list);
        int distinct=list.size();
        int deletions=0;
        for(int i=0;i<distinct-k;i++){
            deletions+=list.get(i);

        }
        return deletions ;
    }
}