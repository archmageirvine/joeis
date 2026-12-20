package irvine.oeis.a246;

import irvine.factor.util.DivisorSumSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A246855 Numbers k such that sigma(k+5) - sigma(k) = k + 5.
 * @author Georg Fischer
 */
public class A246855 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 14;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(BLOCK_SIZE + 5);
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN++ % BLOCK_SIZE);
      if (k == 0) {
        mSieve.sieve(mN);
      }
      if (mSieve.sigma(k + 5) - mSieve.sigma(k) == mN + 5) {
        return Z.valueOf(mN);
      }
    }
  }
}
