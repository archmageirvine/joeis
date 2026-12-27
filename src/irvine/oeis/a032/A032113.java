package irvine.oeis.a032;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032113 "BIJ" (reversible, indistinct, labeled) transform of 3,3,3,3...
 * @author Sean A. Irvine
 */
public class A032113 extends Sequence1 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private final Polynomial<Q> mA = RING.empty();
  private Z mF = Z.ONE;
  private int mN = 0;
  {
    mA.add(Q.ZERO);
  }

  static Polynomial<Q> bij(final Polynomial<Q> p, final int n) {
    final Polynomial<Q> t = RING.subtract(RING.one(), RING.multiply(RING.pow(p, 2, n), Q.TWO.reciprocal()));
    return RING.subtract(SeriesRing.SQ.toPolynomial(SeriesRing.SQ.divide(t, RING.subtract(RING.one(), p)), n), RING.one());
  }

  @Override
  public Z next() {
    mF = mF.multiply(++mN);
    mA.add(new Q(Z.THREE, mF));
    return bij(mA, mN).coeff(mN).multiply(mF).toZ();
  }
}
