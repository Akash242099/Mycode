class Solution {
public:
  
        int p,q;
        vector<int>x{1,-1,0,0};
        vector<int>y{0,0,-1,1};
    void dfs(vector<vector<int>> &land,int i,int j,int n,int m)
    {
        land[i][j]=0;
         p=max(p,i);
         q=max(q,j);
         for(int k=0;k<4;k++){
            int xx=i+x[k];
            int yy=j+y[k];
        if(xx<0 || yy<0 || xx>=n || yy>=m || land[xx][yy]==0)
         continue;
        dfs(land,xx,yy,n,m);  
    }

    }

    vector<vector<int>> findFarmland(vector<vector<int>>& land) {
        
        int n=land.size();
        int m=land[0].size();
        vector<vector<int>>v;
        
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(land[i][j])
                {
              

                    p=i,q=j;
                    dfs(land,i,j,n,m);
                          vector<int>u{i,j,p,q};
                    v.push_back(u);            
                }
            }
        }
        return v;
        
    }
};