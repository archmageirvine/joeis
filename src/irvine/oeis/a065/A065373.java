package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicByteArray;

/**
 * A065373 Number of iterations of A065371 starting at n until 1 is reached.
 * @author Sean A. Irvine
 */
public class A065373 extends Sequence1 {

  // Depths are negative at primes, positive at composites and zero at 1.
  private final DynamicByteArray mDepth = new DynamicByteArray();
  private int mN = 0;
  private int mPi = 0;

  // By complete multiplicativity the depth of a product is the maximum
  // depth of its factors. All proper prime factors in [lo, 2*lo) are < lo.
  private void sieve(final int lo) {
    final long hi = 2L * lo;
    for (int p = 2; p < lo; ++p) {
      final int depth = -mDepth.get(p);
      if (depth > 0) {
        for (long k = ((lo - 1) / p + 1L) * p; k < hi; k += p) {
          if (mDepth.get((int) k) < depth) {
            mDepth.set((int) k, (byte) depth);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (Integer.bitCount(++mN) == 1) {
      sieve(mN);
    }
    int depth = mDepth.get(mN);
    if (depth == 0 && mN > 1) {
      // For a prime p, the first iteration gives p - pi(p).
      depth = 1 + Math.abs(mDepth.get(mN - ++mPi));
      if (depth > Byte.MAX_VALUE) {
        throw new ArithmeticException();
      }
      mDepth.set(mN, (byte) -depth);
    }
    return Z.valueOf(depth);
  }
}
