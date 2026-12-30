package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A228086 a(n) is the least k which satisfies n = k + bitcount(k), or 0 if no such k exists. Here bitcount(k) (or wt(k), A000120) gives the number of 1's in binary representation of nonnegative integer k.
 * @author Gregory Morse
 */
public class A228086 extends LambdaSequence {

  static long preimage(final long n, final boolean least) {
    final long lo = Math.max(0, n - (Long.SIZE - Long.numberOfLeadingZeros(n)));
    for (long j = 0; j <= n - lo; ++j) {
      final long k = least ? lo + j : n - j;
      if (Long.bitCount(k) == n - k) {
        return k;
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A228086() {
    super(0, n -> Z.valueOf(preimage(n, true)));
  }
}
