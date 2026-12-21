class Solution {
    public int countPairs(int[] deliciousness) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = 0;
        int mod = 1000000007;
        for (int i = 0; i < deliciousness.length; i++) {
            int num = deliciousness[i];
            for (int power = 1; power <= (1 << 21); power *= 2) {
                int need = power - num;
                ans = (ans + map.getOrDefault(need, 0)) % mod;
            }
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return ans;
    }
}