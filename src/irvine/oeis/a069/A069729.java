package irvine.oeis.a069;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A069729 Number of rooted non-separable bi-Eulerian planar maps with 2n edges. Bi-Eulerian means all its vertices and faces are of even valency.
 * @author Sean A. Irvine
 */
public class A069729 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private static final Series<Q> C1 = RING.create(Q.NEG_ONE, new Q(-30), new Q(18));
  private static final Series<Q> C2 = RING.create(Q.ONE, new Q(-36), new Q(432), new Q(-1728)); // (1-12*x)^3
  private static final Series<Q> C3 = RING.create(new Q(48), new Q(216), new Q(324), new Q(162)); // 6 * (3*x+2)^3
  private static final Series<Q> C4 = RING.negate(RING.pow(RING.onePlusXToTheN(1), 4)); // -(1+x)^4
  private final Series<Q> mGf = RING.reversion(RING.divide(RING.multiply(C4, RING.add(C1, RING.sqrt(C2))), C3));
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : mGf.coeff(mN).toZ();
  }
}
