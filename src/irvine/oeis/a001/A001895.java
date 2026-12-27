package irvine.oeis.a001;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A001895 Number of rooted planar 2-trees with n nodes.
 * @author Sean A. Irvine
 */
public class A001895 extends Sequence1 {

  private static final Q EIGHTH = new Q(1, 8);
  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> A = RING.create(Arrays.asList(Q.ZERO, Q.FOUR));
  private static final Polynomial<Q> B = RING.create(Arrays.asList(Q.ZERO, Q.ZERO, Q.FOUR));
  private static final Polynomial<Q> C = RING.create(Arrays.asList(Q.FOUR, Q.ZERO, new Q(-8)));
  private static final Polynomial<Q> D = RING.create(Arrays.asList(Q.THREE, Q.TWO));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Polynomial<Q> p = SeriesRing.SQ.toPolynomial(SeriesRing.SQ.sqrt(RING.subtract(RING.one(), A)), mN + 2);
    final Polynomial<Q> q = SeriesRing.SQ.toPolynomial(SeriesRing.SQ.sqrt(RING.subtract(RING.one(), B)), mN + 2);
    final Polynomial<Q> r = RING.multiply(RING.shift(RING.subtract(RING.subtract(C, p), RING.multiply(q, D, mN + 2)), -2), EIGHTH);
    return r.coeff(mN).toZ();
  }
}
