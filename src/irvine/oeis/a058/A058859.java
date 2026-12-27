package irvine.oeis.a058;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A058859 Number of 1-connected rooted cubic planar maps with n faces.
 * @author Sean A. Irvine
 */
public class A058859 extends AbstractSequence {

  /** Construct the sequence. */
  public A058859() {
    super(4);
  }

  private static final PolynomialRing<Z> INNER = new PolynomialRing<>(Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> RING = new PolynomialRing<>("z", INNER);
  private static final Polynomial<Polynomial<Z>> F = RING.create(Arrays.asList(
    INNER.zero(),
    Polynomial.create(1, -2, -4).shift(4),
    INNER.monomial(Z.TWO.negate(), 8)
  ));
  private static final Polynomial<Polynomial<Z>> G = RING.create(Arrays.asList(
    Polynomial.create(1, -11, -1),
    Polynomial.create(-1, 16, -46, -70, -33, -2),
    Polynomial.create(0, 0, 0, 1, -92, -194, -108, -15),
    Polynomial.create(72, 32, -24).shift(7),
    INNER.monomial(Z.valueOf(16), 11)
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
    mCounts = RING.eval(F, mZ0);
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
