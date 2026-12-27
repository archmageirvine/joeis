package irvine.oeis.a058;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A058861 Number of 3-connected rooted cubic planar maps with n faces and girth at least 4.
 * @author Sean A. Irvine
 */
public class A058861 extends AbstractSequence {

  /** Construct the sequence. */
  public A058861() {
    super(4);
  }

  private static final PolynomialRing<Z> INNER = new PolynomialRing<>(Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> RING = new PolynomialRing<>("z", INNER);
  private static final Polynomial<Polynomial<Z>> F = RING.create(Arrays.asList(
    INNER.zero(),
    Polynomial.create(0, 0, 1, -3)
  ));
  private static final Polynomial<Polynomial<Z>> G = RING.create(Arrays.asList(
    Polynomial.create(1, -8, 5, 1),
    Polynomial.create(-1, 14, -59, 82, -45, 4, 4),
    Polynomial.create(-3, -14, 36, -15, -10, 6).shift(4),
    Polynomial.create(-3, 2, 9, -12, 4).shift(8),
    Polynomial.create(-1, 3, -3, 1).shift(12)
  ));
  private static final Polynomial<Polynomial<Z>> DG = RING.diff(G);
  private int mN = 3;
  private Polynomial<Z> mZ0 = INNER.one();

  private int mLimit = 0;
  private Polynomial<Z> mCounts;

  private void compute() {
    // A Newton step doubles the number of known coefficients.
    mLimit = 2 * mLimit + 1;
    final Polynomial<Z> g = RING.eval(G, mZ0);
    final Polynomial<Z> dg = RING.eval(DG, mZ0);
    mZ0 = INNER.subtract(mZ0, SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(g, dg), mLimit));
    mCounts = RING.eval(F, mZ0.shift(4));
  }

  @Override
  public Z next() {
    ++mN;
    while (mN > mLimit) {
      compute();
    }
    return mCounts.coeff(mN);
  }
}
