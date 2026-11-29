class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> map1 = new HashMap<>();
		// count freq
		for (String word : words1) {
			map1.put(word, map1.getOrDefault(word, 0) + 1);
		}
		for (String word : words2) {
			// if the word is present in words1 and its frequency is less than 2, we
			// decrement its frequency by 1
			if (map1.get(word) != null && map1.get(word) < 2) {
				map1.put(word, map1.get(word) - 1);
			}
		}
		return (int) map1.values().stream().filter(v -> v == 0).count();
    }
}