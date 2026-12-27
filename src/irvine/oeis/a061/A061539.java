package irvine.oeis.a061;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A061539 Number of signed permutations in B_n which correspond to smooth Schubert varieties. These permutations avoid the following patterns: (-2 -1) (1 2 -3) (1 -2 -3) (-1 2 -3) (2 -1 -3) (-2 1 -3) (3 -2 1) (2 -4 3 1) (-2 -4 3 1) (3412) (3 4 -1 2) (-3 4 1 2) (4 1 3 -2) (4 -1 3 -2) (4 2 3 1) (4 2 3 -1) (-4 2 3 1).
 * @author Sean A. Irvine
 */
public class A061539 extends Sequence0 {

  // G.f: ((1-5*x+5*x^2)*(1-x)+(2*x-x^2)*(1-x)*sqrt(1-4*x))/(1-6*x+8*x^2-4*x^3).

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private static final Series<Q> NUM1 = RING.multiply(RING.create(Q.ONE, new Q(-5), Q.FIVE), RING.oneMinusXToTheN(1));
  private static final Series<Q> NUM2 = RING.multiply(RING.create(Q.ZERO, Q.TWO, Q.NEG_ONE), RING.oneMinusXToTheN(1));
  private static final Series<Q> DEN = RING.create(Q.ONE, new Q(-6), Q.EIGHT, new Q(-4));
  private final Series<Q> mGf = RING.divide(RING.add(NUM1, RING.multiply(NUM2, RING.sqrt(RING.oneMinusXToTheN(Q.FOUR, 1)))), DEN);
  private int mN = -1;

  @Override
  public Z next() {
    return mGf.coeff(++mN).toZ();
  }
}
