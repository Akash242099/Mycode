class Solution {
    public int minDeletion(String s, int k) {
        int[] chAr = new int[26];
        for (char ch : s.toCharArray()) 
        {
            chAr[ch - 'a']++;
        }

        List<Integer> t = new ArrayList<>();
        for (int x : chAr){
            if (x > 0) t.add(x);
        }

        Collections.sort(t);
        int res = 0;
        for (int i = 0; i < Math.max(0, t.size() - k); i++) {
            res += t.get(i);
        }
        return res;
    }
}