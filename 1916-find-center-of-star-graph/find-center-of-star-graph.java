class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int[] ans=new int[n+2];
        int c=0,res=0;
        for(int[] p:edges){
            ans[p[0]]++;
                ans[p[1]]++;
            if(res<ans[p[0]]){
                res=ans[p[0]];
                c=p[0];
            }
            if(res<ans[p[1]]){
                res=ans[p[1]];
                c=p[1];
            }
        }
        return c;
    }
}