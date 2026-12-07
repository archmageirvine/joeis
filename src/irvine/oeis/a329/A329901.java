package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.PrimorialProductRank;
import irvine.oeis.Sequence1;
import irvine.oeis.a108.A108951;

/**
 * A329901 Inverse permutation to A181815.
 * @author Gregory Morse
 */
public class A329901 extends Sequence1 implements DirectSequence {

  private final A108951 mInflation = new A108951();
  private final PrimorialProductRank mRank = new PrimorialProductRank();
  private long mN = 0;

  @Override
  public Z a(final Z n) {
    return mRank.rank(mInflation.a(n));
  }

  @Override
  public Z a(final long n) {
    return mRank.rank(mInflation.a(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
