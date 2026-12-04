class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> fm = new HashMap<>();
        for (int num : nums) {
            fm.put(num, fm.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : fm.entrySet()) {
            int freq = e.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList();
            }
            buckets[freq].add(e.getKey());
        }

        int[] res = new int[k];
        int idx = 0;
        for (int freq = buckets.length - 1; freq >= 0; freq--) {
            if (buckets[freq] != null) {
                for (int num : buckets[freq]) {
                    res[idx++] = num;
                }
                if (idx == k) {
                    break;
                }
            }
        }
        return res;
    }
}
