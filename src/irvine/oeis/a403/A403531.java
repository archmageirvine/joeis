package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403531 Number of connected labeled planar geodetic graphs on n vertices.
 * @author Gregory Morse
 */
public class A403531 extends Sequence1 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> CYCLE = RING.monomial(Q.HALF, 2);
  private static final Polynomial<Q> BLOCK = RING.add(RING.monomial(new Q(1, 6), 3), RING.monomial(new Q(1, 3), 6));
  private static final Polynomial<Q> DENOM = RING.pow(RING.oneMinusXToTheN(3), 5);
  private int mN = 0;

  @Override
  public Z next() {
    final int degree = mN++;
    final Polynomial<Q> f = RING.add(RING.x(), RING.add(SeriesRing.SQ.toPolynomial(SeriesRing.SQ.divide(CYCLE, RING.oneMinusXToTheN(2)), degree),
      SeriesRing.SQ.toPolynomial(SeriesRing.SQ.divide(BLOCK, DENOM), degree)));
    // Lagrange inversion of R = x*exp(f(R)).
    return RationalSeriesEnum.EXP.s(RING.multiply(f, new Q(mN))).coeff(degree)
      .multiply(Functions.FACTORIAL.z(degree)).divide(mN).toZ();
  }
}
