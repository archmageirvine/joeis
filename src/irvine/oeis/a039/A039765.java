package irvine.oeis.a039;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A039765 Number of edges in the Hasse diagrams for the D-analogs of the partition lattices.
 * @author Sean A. Irvine
 */
public class A039765 extends Sequence0 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> TWO_X = RING.monomial(Q.TWO, 1);
  private static final Polynomial<Q> FOUR_X = RING.monomial(Q.FOUR, 1);
  private static final Polynomial<Q> C = RING.create(Arrays.asList(Q.HALF.negate(), Q.ONE));

  private Z mF = Z.ONE;
  private int mN = -1;

  private Polynomial<Q> e(final long n, final int degree) {
    final Q qn = new Q(n);
    return RING.multiply(SeriesRing.SQ.toPolynomial(RationalSeriesEnum.EXP.s(RING.monomial(qn, 1)), degree), qn.reciprocal());
  }

  private Polynomial<Q> f(final long n, final int degree) {
    final Q qn = new Q(n);
    return RING.multiply(RING.subtract(SeriesRing.SQ.toPolynomial(RationalSeriesEnum.EXP.s(RING.monomial(qn, 1)), degree), RING.one()), qn.reciprocal());
  }

  private Polynomial<Q> g(final long n, final int degree) {
    final Q qn = new Q(n);
    return RING.subtract(RING.multiply(RING.subtract(SeriesRing.SQ.toPolynomial(RationalSeriesEnum.EXP.s(RING.monomial(qn, 1)), degree), RING.one()), qn.reciprocal()), RING.x());
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      mF = mF.multiply(mN);
    }
    final Polynomial<Q> e1 = e(1, mN);
    final Polynomial<Q> a = RING.multiply(f(4, mN), g(1, mN), mN);
    final Polynomial<Q> b = RING.substitute(e1, f(2, mN), mN);

    final Polynomial<Q> c = RING.multiply(e1, g(4, mN), mN);
    final Polynomial<Q> d = RING.substitute(e1, g(2, mN), mN);

    return RING.multiply(a, b, mN).coeff(mN).add(RING.multiply(c, d, mN).coeff(mN)).multiply(mF).toZ();
  }
}
