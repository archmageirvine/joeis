package irvine.oeis.a115;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115905 Numbers k such that k + phi(k) is a triangular number.
 * @author Gregory Morse
 */
public class A115905 extends Sequence1 {

  private static final int BLOCK = 1 << 15;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK);
  private long mN;
  private int mIndex = BLOCK - 1;

  @Override
  public Z next() {
    do {
      ++mN;
      if (++mIndex == BLOCK) {
        mPhi.sieve(mN, 1);
        mIndex = 0;
      }
    } while (!Predicates.TRIANGULAR.is(mN + mPhi.value(mIndex)));
    return Z.valueOf(mN);
  }
}
