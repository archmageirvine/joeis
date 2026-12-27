package irvine.oeis.a003;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;

/**
 * A003237 Number of partially achiral planted trees with n nodes.
 * @author Sean A. Irvine
 */
public class A003237 extends A000081 {

  private int mN = -2;
  final Series<Z> mT2 = SeriesRing.SZ.substitute(rootedTrees(), 2);
  final Series<Z> mQ = SeriesRing.SZ.shift(mT2, -1);
  final Series<Z> mPi = SeriesRing.SZ.divide(mQ, SeriesRing.SZ.subtract(SeriesRing.SZ.one(), mQ));

  protected Polynomial<Z> pi() {
    return SeriesRing.SZ.toPolynomial(mPi, mN);
  }

  @Override
  public Z next() {
    if (++mN == -1) {
      return Z.ZERO;
    }
    super.next();
    return mPi.coeff(mN);
  }
}
