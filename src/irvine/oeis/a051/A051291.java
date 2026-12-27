package irvine.oeis.a051;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A051291 Whitney number of level n of the lattice of the ideals of the fence of order 2*n + 1.
 * @author Sean A. Irvine
 */
public class A051291 extends Sequence0 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> C1 = RING.create(Arrays.asList(Q.ONE, new Q(-2), Q.NEG_ONE, new Q(-2), Q.ONE));
  private static final Polynomial<Q> C2 = RING.oneMinusXToTheN(1);
  private static final Polynomial<Q> C3 = RING.create(Arrays.asList(Q.ONE, Q.ZERO, Q.TWO, Q.NEG_ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    final Polynomial<Q> s = SeriesRing.SQ.toPolynomial(SeriesRing.SQ.sqrt(C1), mN + 1);
    return SeriesRing.SQ.divide(RING.subtract(C3, RING.multiply(s, C2, mN + 1)), RING.multiply(s, Q.TWO).shift(1)).coeff(mN).toZ();
  }
}
