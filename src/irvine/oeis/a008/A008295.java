package irvine.oeis.a008;

import java.util.Arrays;
import java.util.Collections;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;

/**
 * A008295 Triangle read by rows: T(n,k) is the number of partially labeled rooted trees with n vertices, k of which are labeled, 0 &lt;= k &lt;= n.
 * @author Sean A. Irvine
 */
public class A008295 extends A000081 {

  protected static final PolynomialRing<Q> RING_Y = new PolynomialRing<>("y", Rationals.SINGLETON);
  protected static final PolynomialRing<Polynomial<Q>> RING_X = new PolynomialRing<>(RING_Y);
  private static final Polynomial<Polynomial<Q>> Y1 = RING_X.monomial(RING_Y.create(Arrays.asList(Q.ONE, Q.ONE)), 0);
  private final Polynomial<Polynomial<Q>> mExp = RING_X.empty();
  protected Polynomial<Polynomial<Q>> mR = nextR(0);
  protected Polynomial<Polynomial<Q>> mRR = RING_X.zero();
  protected int mN = -1;
  protected int mM = 0;

  private Polynomial<Polynomial<Q>> nextR(final int n) {
    return RING_X.monomial(RING_Y.create(Collections.singletonList(new Q(super.next()))), n);
  }

  protected void updateR() {
    mR = RING_X.add(mR, nextR(mN));
    // With E = exp(RR - R), use E' = (RR - R)' E to extend E by one term.
    if (mN == 1) {
      mExp.add(RING_Y.one());
    } else {
      Polynomial<Q> t = RING_Y.zero();
      for (int k = 1; k < mN; ++k) {
        final Polynomial<Q> d = RING_Y.subtract(mRR.coeff(k), mR.coeff(k));
        t = RING_Y.add(t, RING_Y.multiply(RING_Y.multiply(d, mExp.coeff(mN - 1 - k)), new Q(k, mN - 1)));
      }
      mExp.add(t);
    }
    mRR = RING_X.multiply(RING_X.multiply(Y1, mR), mExp, mN);
    mM = 0;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      if (++mN == 0) {
        return Z.ONE;
      }
      updateR();
    }
    return mRR.coeff(mN).coeff(mM).multiply(Functions.FACTORIAL.z(mM)).toZ();
  }

}
