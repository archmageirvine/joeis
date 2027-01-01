package irvine.oeis.a115;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115906 Numbers k such that k + sigma(k) + phi(k) is a triangular number.
 * @author Gregory Morse
 */
public class A115906 extends Sequence1 {

  private static final int BLOCK = 1 << 15;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK);
  private final SegmentedMultiplicativeSieve mSigma = SegmentedMultiplicativeSieve.sigma(BLOCK);
  private long mN;
  private int mIndex = BLOCK - 1;

  @Override
  public Z next() {
    do {
      ++mN;
      if (++mIndex == BLOCK) {
        mPhi.sieve(mN, 1);
        mSigma.sieve(mN, 1);
        mIndex = 0;
      }
    } while (!Predicates.TRIANGULAR.is(mN + mPhi.value(mIndex) + mSigma.value(mIndex)));
    return Z.valueOf(mN);
  }
}
