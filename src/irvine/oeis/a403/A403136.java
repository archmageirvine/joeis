package irvine.oeis.a403;

import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403136 Number of unlabeled rooted series-parallel (N-free) n-element posets with Hasse in-degree in {1,2} off the unique minimum and Hasse out-degree at most 2.
 * @author Sean A. Irvine
 */
public class A403136 extends Sequence1 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private static final PolynomialRingField<Q> RING = new PolynomialRingField<>(Rationals.SINGLETON);
  private final Series<Q> mB = SQ.shift(Series.create(new A403137()), 1);
  private final Series<Q> mI = SQ.add(SQ.x(), SQ.divide(SQ.add(SQ.square(mB), SQ.substitute(mB, 2)), Q.TWO));
  private final Series<Q> mJ = SQ.divide(SQ.x(), SQ.subtract(SQ.one(), mI));
  private Polynomial<Q> mR = RING.x();
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN > 1) {
      final Polynomial<Q> t = RING.divide(RING.add(RING.pow(mR, 2, mN), mR.substitutePower(2, mN)), Q.TWO);
      mR = RING.add(SQ.toPolynomial(mB, mN), RING.multiply(t, SQ.toPolynomial(mJ, mN), mN));
    }
    return mR.coeff(mN).toZ();
  }
}
