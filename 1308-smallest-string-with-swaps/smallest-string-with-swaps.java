class Solution {
    class DSU {
    private int[] parent;
    private int[] rank;
    public DSU(int n) {
        parent = new int[n];
        rank = new int[n];
   
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);  
        }
        return parent[x];
    }
    public boolean union(int x, int y) {
        int px = find(x);
        int py = find(y);
        if (px == py) {
            return false; 
        }
     
        if (rank[px] < rank[py]) {
        parent[px] = py;
        } 
        else {
        parent[py] = px;
        if (rank[px] == rank[py]) {
            rank[px]++;
        }
}
       
        return true;
    }

}
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        DSU dsu=new DSU(s.length());
        StringBuilder str=new StringBuilder(s);
        for(List<Integer> pair:pairs){
          dsu.union(pair.get(0),pair.get(1));
        }
            int l=0;
            for (int i = 0; i < s.length(); i++) {
             dsu.find(i);
            }
        
        HashMap<Integer,List<Integer>> hm=new HashMap<>();
        int k=0;
          for(int par:dsu.parent){ 
            hm.putIfAbsent(par, new ArrayList<>());
            hm.get(par).add(k);
          k++;
        }
          for(Map.Entry<Integer,List<Integer>> ent:hm.entrySet()){ 
            String sr="";
            for(int i=0;i<ent.getValue().size();i++){
                sr+=s.charAt(ent.getValue().get(i));
            }
            System.out.println(sr);
            char[] chs=sr.toCharArray();
            Arrays.sort(chs);
            String st=new String(chs);
          
            int j=0;
              for(int i=0;i<ent.getValue().size();i++){
                str.setCharAt(ent.getValue().get(i),st.charAt(j));
                j++;
            }

        }
        return str.toString();
    }
}
