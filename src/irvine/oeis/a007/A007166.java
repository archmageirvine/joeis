package irvine.oeis.a007;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A007166 Number of blobs with 2n+1 edges.
 * @author Sean A. Irvine
 */
public class A007166 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A007166(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A007166() {
    super(0);
  }

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mS = RING.zero();
  private int mN = 0;

  static Series<Z> product(final Polynomial<Z> s, final int n) {
    Polynomial<Z> p = RING.one();
    for (int i = 1; i < n; i += 2) {
      p = RING.multiply(p, RING.powz(RING.oneMinusXToTheN(i), s.coeff(i), n), n);
    }
    return SeriesRing.SZ.divide(SeriesRing.SZ.one(), SeriesRing.SZ.create(p));
  }

  protected Z select(final Polynomial<Z> s, final Polynomial<Z> b, final int n) {
    return b.coeff(2L * n - 1);
  }

  @Override
  public Z next() {
    ++mN;
    final int n = 2 * mN;
    final Series<Z> p = product(mS, n);
    final Z[] coeff = new Z[n];
    Arrays.fill(coeff, Z.ZERO);
    coeff[0] = Z.ZERO;
    coeff[1] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      coeff[k] = coeff[k].subtract(mS.coeff(k));
      if ((k & 1) == 1) {
        coeff[k] = coeff[k].add(p.coeff(k));
      }
    }
    final Polynomial<Z> b = RING.create(Arrays.asList(coeff));
    mS = A007161.skeins(b, n);
    return select(mS, b, mN);
  }
}
