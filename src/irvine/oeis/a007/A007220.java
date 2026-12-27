package irvine.oeis.a007;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A007220 Almost-convex polygons of perimeter 2n on square lattice.
 * @author Sean A. Irvine
 */
public class A007220 extends AbstractSequence {

  /** Construct the sequence. */
  public A007220() {
    super(6);
  }

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Q> A = RING.create(Arrays.asList(Q.ZERO, Q.ZERO, Q.ZERO, new Q(16), new Q(-144), new Q(400), new Q(-368), new Q(48)));
  private static final Polynomial<Q> B = RING.create(Arrays.asList(Q.ZERO, Q.ZERO, Q.ZERO, new Q(-16), new Q(224), new Q(-1200), new Q(3092), new Q(-3892), new Q(2140), new Q(-360), new Q(96)));
  private static final Polynomial<Q> S = RING.oneMinusXToTheN(1);
  private static final Polynomial<Q> T = RING.oneMinusXToTheN(Q.FOUR, 1);
  private static final Polynomial<Q> C = RING.pow(T, 5);
  private static final Polynomial<Q> D = RING.multiply(S, RING.multiply(RING.create(Arrays.asList(Q.ONE, new Q(-3), Q.ONE)), RING.pow(T, 3)));

  private int mN = 5;

  @Override
  public Z next() {
    ++mN;
    final Q a = SeriesRing.SQ.divide(A, RING.multiply(S, SeriesRing.SQ.toPolynomial(SeriesRing.SQ.sqrt(C), mN))).coeff(mN);
    final Q b = SeriesRing.SQ.divide(B, D).coeff(mN);
    return a.add(b).toZ();
  }
}
