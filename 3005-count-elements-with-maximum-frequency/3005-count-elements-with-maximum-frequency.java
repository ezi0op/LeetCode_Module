class Solution {
    public int maxFrequencyElements(int[] nums) {
        int max = Integer.MIN_VALUE;
		int[] freq = new int[1001];
		// counting the frequency of each element in the array and updating the maximum
		// frequency
		for (int ele : nums) {
			freq[ele]++;
			max = Math.max(max, freq[ele]);
		}
		int count = 0;
		// iterating through the frequency array and counting the number of elements
		// that have the maximum frequencySF
		for (int i = 0; i < freq.length; i++) {
			if (freq[i] == max) {
				count += max;
			}
		}
		return count;
    }
}