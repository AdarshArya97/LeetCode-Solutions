class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (map.size() <= k) return 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int f : map.values()) {
            pq.add(f);
        }

        int remove = map.size() - k;
        int ans = 0;

        for (int i = 0; i < remove; i++) {
            ans += pq.poll();
        }

        return ans;
    }
}