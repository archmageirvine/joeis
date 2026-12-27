package irvine.oeis.a333;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A333006 Number of rooted level-2 phylogenetic networks with n labeled leaves, when multiple (i.e., parallel) edges are not allowed.
 * @author Sean A. Irvine
 */
public class A333006 extends Sequence1 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> NUM = RING.create(Arrays.asList(Q.ZERO, new Q(36), new Q(-102), new Q(159), new Q(-148), new Q(81), new Q(-24), Q.THREE));
  private static final Polynomial<Q> DEN = RING.multiply(RING.pow(RING.oneMinusXToTheN(1), 6), Q.FOUR);

  private int mN = 0;
  private Z mF = Z.ONE;
  private Polynomial<Q> mU = RING.zero();

  private Polynomial<Q> phi(final Polynomial<Q> u, final int maxDegree) {
    return RING.substitute(SeriesRing.SQ.toPolynomial(SeriesRing.SQ.divide(RING.one(), RING.subtract(RING.one(), SeriesRing.SQ.toPolynomial(SeriesRing.SQ.divide(NUM, DEN), maxDegree))), maxDegree), u, maxDegree);
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      mF = mF.multiply(mN);
    }
    mU = phi(mU, mN).shift(1);
    return mU.coeff(mN).multiply(mF).toZ();
  }
}
