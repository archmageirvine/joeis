package irvine.oeis.a058;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A058860 Number of 2-connected rooted cubic planar maps with n faces.
 * @author Sean A. Irvine
 */
public class A058860 extends AbstractSequence {

  /** Construct the sequence. */
  public A058860() {
    super(4);
  }

  private static final PolynomialRing<Z> INNER = new PolynomialRing<>(Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> RING = new PolynomialRing<>("z", INNER);
  private static final Polynomial<Polynomial<Z>> G = RING.create(Arrays.asList(
    Polynomial.create(-1, 13, -3, -1),
    Polynomial.create(1, -14, 3, -40, -5, 6, 1),
    Polynomial.create(0, 0, 8, 72, 24, 8),
    INNER.monomial(Z.valueOf(16), 4)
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
    final Polynomial<Z> num = INNER.multiply(Polynomial.create(1, -2), INNER.subtract(mZ0, INNER.one())).shift(3);
    mCounts = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(num, Polynomial.create(1, 1)), mLimit);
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
