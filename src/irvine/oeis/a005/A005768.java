package irvine.oeis.a005;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A005768 Number of convex polygons of length 2n on square lattice whose leftmost bottom vertex is strictly to the left of the rightmost top vertex.
 * @author Sean A. Irvine
 */
public class A005768 extends Sequence2 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> NUM = RING.create(Arrays.asList(Q.ONE, new Q(-8), new Q(21), new Q(-19), Q.FOUR));
  private static final Polynomial<Q> DEN = RING.create(Arrays.asList(Q.ONE, new Q(-10), new Q(32), new Q(-32)));
  private static final Polynomial<Q> C = RING.create(Arrays.asList(Q.ZERO, new Q(-12), new Q(48), new Q(-64)));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    final Z a = SeriesRing.SQ.divide(NUM, DEN).coeff(mN).toZ();
    final Z c = mN < 2 ? Z.ZERO : SeriesRing.SQ.inverse(SeriesRing.SQ.sqrt(RING.add(RING.one(), C))).coeff(mN - 2).multiply(2).toZ();
    return a.subtract(c);
  }
}
