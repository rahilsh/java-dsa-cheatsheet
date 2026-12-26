import static java.lang.IO.println;

void main() {
  int n = 40; // 101000
  println("bitCount=" + Integer.bitCount(n));
  println("highestOneBit=" + Integer.highestOneBit(n));
  println("trailingZeros=" + Integer.numberOfTrailingZeros(n));
  println("isPowerOfTwo=" + isPowerOfTwo(64));
  println("singleNumber=" + singleNumber(new int[] {4, 1, 2, 1, 2}));
  println("reverseBits=" + Integer.toUnsignedString(reverseBits(10)));
}

/* Returns true if n is a positive power of two; O(1) time. */
boolean isPowerOfTwo(int n) {
  return n > 0 && (n & (n - 1)) == 0;
}

/* Finds the element appearing once when all others appear twice; O(n) time, O(1) space. */
int singleNumber(int[] nums) {
  int xor = 0;
  for (int x : nums) {
    xor ^= x;
  }
  return xor;
}

/* Reverses the 32 bits of n; O(1) time (fixed 32 iterations). */
int reverseBits(int n) {
  int res = 0;
  for (int i = 0; i < 32; i++) {
    res = (res << 1) | (n & 1);
    n >>>= 1;
  }
  return res;
}
