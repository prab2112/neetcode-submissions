class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];
        Map<Integer, Integer> freqMap = new TreeMap<>();
        for (int i : nums) {
            freqMap.merge(i, 1, Integer::sum);
            // freqMap.putIfPresent(i,++freqMap.get(i));
        }
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(freqMap.entrySet());
        list.sort(Map.Entry.comparingByValue());
        for (int i = 0; i < k; i++) {
            res[i] = list.get(list.size() - 1 - i).getKey();
        }
        return res;
    }
}
