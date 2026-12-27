package irvine.oeis.a058;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A058700 Coefficients of replicable function number 49a.
 * @author Sean A. Irvine
 */
public class A058700 extends AbstractSequence {

  /** Construct the sequence. */
  public A058700() {
    super(-1);
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> X7 = RING.monomial(Z.ONE, 7);
  private static final Polynomial<Z> X49 = RING.monomial(Z.ONE, 49);
  private int mN = -1;

  private int mLimit = -1;
  private Polynomial<Z> mCounts;

  private Polynomial<Z> compute(final int n) {
    final Polynomial<Z> eta1 = RING.eta(RING.x(), n);
    final Polynomial<Z> eta7 = RING.eta(X7, n);
    final Polynomial<Z> eta49 = RING.eta(X49, n);
    final Polynomial<Z> eta1b = RING.multiply(eta1, eta1, n);
    final Polynomial<Z> eta49b = RING.multiply(RING.multiply(eta49, eta49, n), Z.SEVEN);
    final Polynomial<Z> num = RING.add(RING.pow(eta7, 4, n), RING.multiply(eta1b, eta49b, n).shift(3));
    final Polynomial<Z> t = RING.add(RING.add(eta1b, RING.multiply(RING.multiply(eta1, eta49, n), Z.SEVEN).shift(2)), eta49b.shift(4));
    final Polynomial<Z> den = RING.multiply(RING.multiply(eta1, eta49, n), t);
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(num, den), n);
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = 2 * mN;
      mCounts = compute(mLimit);
    }
    return mN == 1 ? Z.ZERO : mCounts.coeff(mN);
  }
}
