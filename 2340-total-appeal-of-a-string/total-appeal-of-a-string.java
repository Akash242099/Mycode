class Solution {
    public long appealSum(String s) {
        int n=s.length();
        int[] ind=new int[26];
        Arrays.fill(ind,-1);
        long ans=0;
        for(int i=0;i<n;i++){
            if(ind[s.charAt(i)-'a']==-1){
              ans+=((long)(i+1)*(n-i));
            }
            else{  
              ans+=((long)(i-ind[s.charAt(i)-'a'])*(n-i));
            }
            ind[s.charAt(i)-'a']=i;
        }
        return ans;
    }
}