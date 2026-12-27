package irvine.oeis.a064;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A064521 Number of rooted 5-connected planar triangulations with 2n faces.
 * @author Sean A. Irvine
 */
public class A064521 extends AbstractSequence {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private final Polynomial<Q> mS = Polynomial.create(Q.ZERO);
  private int mN = 9;

  /** Construct the sequence. */
  public A064521() {
    super(10);
  }

  // Wanless's auxiliary series satisfies
  // s(s+2)(1+s)^4 + 2w(4s^2+2s+1)(1+s)^2 - w^2 = 0.
  // Its new coefficient occurs only in the linear term 2s.
  private void extend(final int n) {
    final Polynomial<Q> v = RING.pow(RING.add(RING.one(), mS), 2, n);
    final Polynomial<Q> a = RING.subtract(v, RING.one());
    final Polynomial<Q> b = RING.add(RING.one(), RING.multiply(RING.multiply(mS, RING.add(RING.one(), RING.multiply(mS, Q.TWO)), n), Q.TWO));
    final Q u = RING.multiply(a, RING.pow(v, 2, n), n).coeff(n);
    final Q t = RING.multiply(b, v, n).coeff(n - 1);
    mS.add((n == 2 ? Q.HALF : Q.ZERO).subtract(t).subtract(u.divide(Q.TWO)));
  }

  @Override
  public Z next() {
    ++mN;
    while (mS.size() <= mN) {
      extend(mS.size());
    }
    final Polynomial<Q> s1 = RING.pow(RING.add(RING.one(), mS), 3, mN);
    final Polynomial<Q> s3 = RING.multiply(mS, Q.THREE);
    final Polynomial<Q> num = RING.add(RING.subtract(s3, RING.one()).shift(1), RING.multiply(RING.subtract(s3, Polynomial.create(Q.TWO)), s1, mN));
    final Polynomial<Q> den = RING.subtract(RING.add(RING.add(Polynomial.create(Q.TWO), s3), RING.x()), RING.pow(mS, 3, mN));
    // For n >= 10 the remaining rational summand contributes 3*(-1)^n.
    final Q t = SeriesRing.SQ.divide(RING.multiply(s1, num, mN), RING.pow(den, 3, mN)).coeff(mN - 1);
    return t.multiply(4).toZ().add((mN & 1) == 0 ? 3 : -3);
  }
}
