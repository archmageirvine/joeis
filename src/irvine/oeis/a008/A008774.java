package irvine.oeis.a008;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A008774 Theta series of (probably nonexistent) exceptionally good 16-dimensional sphere packing.
 * @author Sean A. Irvine
 */
public class A008774 extends Sequence0 {

  // After Michael Somos

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> X2 = RING.monomial(Z.ONE, 2);
  private static final Polynomial<Z> X4 = RING.monomial(Z.ONE, 4);
  private static final Z Z32 = Z.valueOf(32);
  private static final Z Z4096 = Z.valueOf(4096);
  private static final Z Z3840 = Z.valueOf(3840);
  private int mN = -1;

  private int mLimit = -1;
  private Polynomial<Z> mCounts;

  private Polynomial<Z> compute(final int n) {
    final Polynomial<Z> a1 = RING.pow(RING.eta(RING.x(), n), 8);
    final Polynomial<Z> a2 = RING.pow(RING.eta(X2, n), 8);
    final Polynomial<Z> a4 = RING.pow(RING.eta(X4, n), 8);
    final Polynomial<Z> b = RING.add(RING.add(RING.pow(a2, 6, n),
      RING.multiply(RING.multiply(RING.pow(a2, 3, n).shift(2), RING.pow(a4, 3, n)), Z32)),
      RING.multiply(RING.pow(a4, 6, n).shift(4), Z4096));
    final Polynomial<Z> c = RING.add(RING.multiply(RING.pow(a1, 2, n), a4, n), RING.pow(a2, 3, n));
    final Polynomial<Z> num = RING.add(RING.multiply(a1, b), RING.multiply(RING.multiply(RING.pow(a4, 4, n).shift(3), c, n), Z3840));
    final Polynomial<Z> den = RING.multiply(a1, RING.multiply(RING.pow(a2, 2, n), RING.pow(a4, 2, n), n), n);
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(num, den), n);
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = 2 * mN;
      mCounts = compute(mLimit);
    }
    return mCounts.coeff(mN);
  }
}
