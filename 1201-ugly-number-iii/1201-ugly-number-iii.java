class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        
    // finding the least common multiple (LCM) of a, b, and c using the lcmUgly
		// method
		long lcm_ab = lcmUgly(a, b);
		long lcm_ac = lcmUgly(a, c);
		long lcm_bc = lcmUgly(b, c);

		long lcm_abc = lcmUgly(lcm_ab, c);

		long left = 1;
		long right = Integer.MAX_VALUE;

		while (left < right) {
			// calculate mid
			long mid = left + (right - left) / 2;

			// calculate the number of ugly numbers less than or equal to mid using the
			// inclusion-exclusion principle
			long count = mid / a + mid / b + mid / c - mid / lcm_ab - mid / lcm_bc - mid / lcm_ac + mid / lcm_abc;

			if (count >= n) {
				right = mid;
			} else {
				left = mid + 1;
			}

		}
		return (int) left;

	}

	// calculate gcd
	private static long gcdUgly(long a, long b) {
		if (b == 0) {
			return a;
		}
		return gcdUgly(b, a % b);
	}

	// calculate lcm
	private static long lcmUgly(long a, long c) {
		return (long) a * c / gcdUgly(a, c);
	}
}