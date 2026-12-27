package irvine.oeis.a053;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A053791 Number of walks of length n on the square lattice that start from (0,0) and do not touch the nonpositive real axis once they have left their starting point.
 * @author Sean A. Irvine
 */
public class A053791 extends Sequence0 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> C = RING.monomial(Q.FOUR, 1);
  private static final Polynomial<Q> C3 = RING.pow(RING.oneMinusXToTheN(Q.FOUR, 1), 3);
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    final SeriesRing<Q> ring = SeriesRing.SQ;
    final Series<Q> plus = ring.add(ring.one(), ring.sqrt(ring.add(ring.one(), C)));
    final Series<Q> minus = ring.add(ring.one(), ring.sqrt(ring.subtract(ring.one(), C)));
    final Series<Q> ratio = ring.divide(ring.multiply(plus, minus), ring.sqrt(C3));
    return ring.sqrt(ring.divide(ratio, Q.FOUR)).coeff(mN).toZ();
  }
}
