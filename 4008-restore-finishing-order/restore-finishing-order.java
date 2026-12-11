class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int []ans=new int[friends.length];
        int i=0;
        Set<Integer> s=new HashSet<>();
        for(int n:friends)
        {
            s.add(n);
        }
        for(int o:order)
        {
            if(s.contains(o))
            {
                ans[i]=o;
                i++;
            }
        }
        return ans;

        
    }
}