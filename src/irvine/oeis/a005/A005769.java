package irvine.oeis.a005;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A005769 Number of convex polygons of length 2n on square lattice whose leftmost bottom vertex is strictly to the right of the rightmost top vertex.
 * @author Sean A. Irvine
 */
public class A005769 extends AbstractSequence {

  /** Construct the sequence. */
  public A005769() {
    super(6);
  }

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> NUM = RING.create(Arrays.asList(Q.TWO, new Q(-20), new Q(75), new Q(-127), new Q(95), new Q(-27), Q.FOUR));
  private static final Polynomial<Q> DEN = RING.create(Arrays.asList(Q.ONE, new Q(-16), new Q(103), new Q(-340), new Q(605), new Q(-554), new Q(224), new Q(-32)));
  private static final Polynomial<Q> C = RING.create(Arrays.asList(Q.ZERO, new Q(-12), new Q(48), new Q(-64)));
  private int mN = 1;

  @Override
  public Z next() {
    ++mN;
    final Z a = SeriesRing.SQ.divide(NUM, DEN).coeff(mN).toZ();
    final Z c = SeriesRing.SQ.inverse(SeriesRing.SQ.sqrt(RING.add(RING.one(), C))).coeff(mN).multiply(2).toZ();
    return a.subtract(c);
  }
}
