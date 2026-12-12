class Solution {
    public int maxFreqSum(String s) {
        int []freq=new int[26];
        int mv=0;
        int mc=0;
        for(char ch:s.toCharArray())
        {
            int i=ch-'a';
            freq[i]++;
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                mv=Math.max(mv,freq[i]);
            }
            else
            {
                mc=Math.max(mc,freq[i]);
            }
        }
        return mc+mv;
        
    }
}