package irvine.oeis.a007;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * A007161 Number of blobs with vertical symmetry.
 * @author Sean A. Irvine
 */
public class A007161 extends A007165 {

  /** Construct the sequence. */
  public A007161() {
    super(0);
  }

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mH = RING.zero();
  private Polynomial<Z> mC = RING.x();
  private int mN = 0;

  // x + d^3 / (1 - d^2)
  static Polynomial<Z> skeins(final Polynomial<Z> d, final int n) {
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> t = ring.create(d);
    return RING.add(RING.x(), ring.toPolynomial(ring.divide(ring.pow(t, 3), ring.subtract(ring.one(), ring.square(t))), n));
  }

  protected Z select(final Polynomial<Z> c, final Polynomial<Z> d, final int n) {
    return c.coeff(2L * n - 1);
  }

  @Override
  public Z next() {
    ++mN;
    final int n = 2 * mN;
    mH = RING.add(mH, RING.monomial(super.next(), n));
    final Polynomial<Z> d = RING.add(RING.x(), RING.multiply(mH, mC, n));
    mC = skeins(d, n);
    return select(mC, d, mN);
  }
}
