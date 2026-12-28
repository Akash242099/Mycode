class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] pref=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]!=0){
               pref[Math.max(0,i-lights[i])]++;
               pref[Math.min(n,i+lights[i]+1)]--;
            }
        }
         for(int i=1;i<=n;i++){
          pref[i]+=pref[i-1];
        }
        // for(int i=0;i<n;i++){
        //   System.out.print(pref[i]+" ");
        // }
       // System.out.println();
         int ans=0;
        // int j=0;
        // while(j<n && pref[j]!=0){
        //     j++;
        // }
        // int k=n-1;
        // while(k>j && pref[k]!=0){
        //     k--;
        // }
        // if(j>k)return 0;
        //  // System.out.println(j+"  "+k);
        // for(int i=j+1;i<=k-1;i++){
        //   if(pref[i]==0){
        //     ans++;
        //     pref[i]++;
        //     pref[Math.max(0,i-1)]++;
        //     pref[Math.min(n-1,i+1)]++;
        //   }
        // }
        // if(pref[j]==0) ans++;
        // if(pref[k]==0) ans++;
int z=0;
         for(int i=0;i<n;i++){
          if(pref[i]==0){
           z++;
          }
          else{
            int p=(z%3==0)?(z/3):((z/3)+1);
            ans+=p;
            z=0;
          }
        }
        if(z!=0) {
            int p=(z%3==0)?(z/3):((z/3)+1);
            ans+=p;
        }
        return ans;
    }
}