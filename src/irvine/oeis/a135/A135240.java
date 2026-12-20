package irvine.oeis.a135;

import irvine.factor.util.DivisorSumSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A135240 Numbers k such that phi(sigma(k)) = 2*k.
 * @author Georg Fischer
 */
public class A135240 extends Sequence1 {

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
      final long s = mSieve.sigma(k);
      // For even s, phi(s) is at most s/2.
      if (((s & 1) != 0 || s / 4 >= mN) && Functions.PHI.l(s) == 2 * mN) {
        return Z.valueOf(mN);
      }
    }
  }
}
