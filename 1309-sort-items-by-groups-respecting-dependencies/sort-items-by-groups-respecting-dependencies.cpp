class Solution {
public:
    vector<int> sortItems(int n, int m, vector<int>& group, vector<vector<int>>& b) {
        vector<int> item(n);
        vector<int> item_adj[n];
        int gd = m;
        for (int i  = 0; i < group.size(); i++) {
            if (group[i] == -1) {
                group[i] = gd++;
            }
        }
        vector<int> groupInd(gd);
        vector<vector<int>> group_adj(gd);
        for (int i = 0; i < b.size(); i++) {
            for (int j = 0; j < b[i].size(); j++) {
                int items = b[i][j];
                item[i]++;
                item_adj[items].push_back(i);
            
                if (group[items] != group[i]) {
                    groupInd[group[i]]++;
                    group_adj[group[items]].push_back(group[i]);
                }
            }
        }
        queue<int> q;
        vector<int> item_order;
        for (int i = 0; i < item.size(); i++) {
            if (item[i] == 0) q.push(i);
        }
        while (!q.empty()) {
            auto cur = q.front(); q.pop();
            item_order.push_back(cur);
            for (auto it : item_adj[cur]) {
                item[it]--;
                if (item[it] == 0) q.push(it);
            }
        }
        vector<int> go;
        for (int i = 0; i < groupInd.size(); i++) {
            if (groupInd[i] == 0) q.push(i);
        }
        while (!q.empty()) {
            auto cur = q.front(); q.pop();
            go.push_back(cur);
            for (auto it : group_adj[cur]) {
                groupInd[it]--;
                if (groupInd[it] == 0) q.push(it);
            }
        }
        if (item_order.size() != n) return {};
        if (go.size() != gd) return {};
        unordered_map<int, vector<int>> sg;
        for (int i = 0; i < item_order.size(); i++) {
            sg[group[item_order[i]]].push_back(item_order[i]);
        }
        vector<int> ret;
        for (int i = 0; i < go.size(); i++) {
            for (int j = 0; j < sg[go[i]].size(); j++) {
                ret.push_back(sg[go[i]][j]);
            }
        }
        return ret;
        
    }
};