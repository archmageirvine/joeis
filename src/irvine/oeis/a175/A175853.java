package irvine.oeis.a175;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175853 (2*n-1)-perfect numbers.
 * @author Georg Fischer
 */
public class A175853 extends Sequence1 {

  private static final int SIZE = 1 << 15;
  private final SegmentedMultiplicativeSieve mSigma = SegmentedMultiplicativeSieve.sigma(SIZE);
  private final SegmentedMultiplicativeSieve mTau = new SegmentedMultiplicativeSieve(SIZE, (p, e) -> e + 1);
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN % SIZE);
      if (k == 0) {
        mSigma.sieve(mN + 1, 1);
        mTau.sieve(mN + 1, 1);
      }
      ++mN;
      // Sum_{d|n} (2d - 1) = 2(2n - 1).
      if (Math.multiplyExact(2, mSigma.value(k) - mN - mN) == mTau.value(k) - 2) {
        return Z.valueOf(mN);
      }
    }
  }
}
