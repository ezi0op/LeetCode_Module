class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
		for (char c : s.toCharArray()) {
			int n = st.length();
			if (n > 0) {
				// check if the last character in the StringBuilder is adjacent to the current
				// character
				char last = st.charAt(n - 1);
				// if the absolute difference between the ASCII values of the last character and
				// the
				// current character is 1 or 25, we remove the last character from the
				if (Math.abs(last - c) == 1 || Math.abs(last- c) == 25) {
					st.deleteCharAt(n - 1);
					continue;
				}
			}
			st.append(c);
		}
		return st.toString();
    }
}