package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000368 Number of connected graphs with one cycle of length 4.
 * @author Sean A. Irvine
 */
public class A000368 extends A000081 {

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mR = rootedTrees();
  private final Series<Z> mR2 = SERIES.substitute(mR, 2);
  private final Series<Z> mFourth = SERIES.pow(mR, 4);
  private final Series<Z> mMixed = SERIES.multiply(SERIES.square(mR), mR2);
  private final Series<Z> mPairs = SERIES.square(mR2);
  private final Series<Z> mR4 = SERIES.substitute(mR, 4);

  /** Construct the sequence. */
  public A000368() {
    setOffset(4);
    for (int k = 0; k <= 4; ++k) {
      super.next();
    }
  }

  @Override
  public Z next() {
    final int n = size() - 1;
    super.next();
    return mFourth.coeff(n).add(mMixed.coeff(n).multiply2()).add(mPairs.coeff(n).multiply(3))
      .add(mR4.coeff(n).multiply2()).divide(8);
  }
}
