package irvine.oeis.a334;

import irvine.factor.util.DivisorSumSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A334128 Integers m such that sigma(m) + sigma(7*m) = 16*m.
 * @author Georg Fischer
 */
public class A334128 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 14;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(BLOCK_SIZE);
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN++ % BLOCK_SIZE);
      if (k == 0) {
        mSieve.sieve(mN);
      }
      // Write m = 7^e u with 7 not dividing u. Then sigma(7m) = 7 sigma(m) + sigma(u).
      long u = mN;
      long sum = 1;
      while (u % 7 == 0) {
        u /= 7;
        sum = 7 * sum + 1;
      }
      final long s = mSieve.sigma(k);
      if (Math.addExact(Math.multiplyExact(8, s), s / sum) == Math.multiplyExact(16, mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
