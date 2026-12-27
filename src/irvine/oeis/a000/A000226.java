package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000226 Number of n-node unlabeled connected graphs with one cycle of length 3.
 * @author Sean A. Irvine
 */
public class A000226 extends A000081 {

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mR = rootedTrees();
  private final Series<Z> mR2 = SERIES.substitute(mR, 2);
  private final Series<Z> mCube = SERIES.pow(mR, 3);
  private final Series<Z> mMixed = SERIES.multiply(mR, mR2);
  private final Series<Z> mR3 = SERIES.substitute(mR, 3);

  /** Construct the sequence. */
  public A000226() {
    setOffset(3);
    for (int k = 0; k <= 3; ++k) {
      super.next();
    }
  }

  @Override
  public Z next() {
    final int n = size() - 1;
    super.next();
    return mCube.coeff(n).add(mMixed.coeff(n).multiply(3)).add(mR3.coeff(n).multiply2()).divide(6);
  }
}
