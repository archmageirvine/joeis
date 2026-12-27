package irvine.oeis.a003;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A003240 Number of partially achiral rooted trees.
 * @author Sean A. Irvine
 */
public class A003240 extends A003237 {

  private int mN = 0;

  {
    setOffset(1);
    super.next();
  }

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  final Series<Z> mSquare = SERIES.square(mPi);
  final Series<Z> mPi2 = SERIES.substitute(mPi, 2);
  // Since pi = q/(1-q), 2 theta = pi + pi^2 + q - q pi(x^2).
  private final Series<Z> mTheta = SERIES.divide(SERIES.add(SERIES.add(mPi, mSquare),
    SERIES.multiply(mQ, SERIES.subtract(SERIES.one(), mPi2))), Z.TWO);

  protected Polynomial<Z> theta() {
    return SERIES.toPolynomial(mTheta, mN);
  }

  @Override
  public Z next() {
    super.next();
    if (++mN == 1) {
      return Z.ONE;
    }
    return mTheta.coeff(mN);
  }
}
