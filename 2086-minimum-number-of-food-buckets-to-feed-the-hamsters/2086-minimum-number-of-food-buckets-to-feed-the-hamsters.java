class Solution {
    public int minimumBuckets(String h) {
      int n = h.length();
		int b = 0;
		for (int i = 0; i < n; i++) {
			if (h.charAt(i) != 'H') {
				continue;
			}
			// if the next character is '.' we can place a bucket there and skip the next
			// character
			if (i + 1 < n && h.charAt(i + 1) == '.') {
				++b;
				i += 2;
				// if the next character is not '.' we check if the previous character is '.'
				// and place a bucket there
			} else if (i > 0 && h.charAt(i - 1) == '.') {
				++b;
			} else {
				return -1;
			}
		}
		return b;
    }
}