class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for(String word : words){
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        List<String> candidate = new ArrayList<>(freq.keySet());
        candidate.sort((w1,w2) -> {
            int f1 = freq.get(w1);
            int f2 = freq.get(w2);
            if(f1 != f2){
                // 
                return f2 - f1;
            }
            return w1.compareTo(w2);
        });
        return candidate.subList(0, k);
    }
}