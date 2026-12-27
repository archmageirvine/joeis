package irvine.oeis.a096;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A096419 Number of cyclically symmetric plane partitions (Macdonald's plane partition conjecture).
 * @author Sean A. Irvine
 */
public class A096419 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 0;

  private Polynomial<Z> innerProduct(final int i, final int m, final int n) {
    Polynomial<Z> num = RING.one();
    Polynomial<Z> den = RING.one();
    for (int j = i; j <= m; ++j) {
      num = RING.multiply(num, RING.oneMinusXToTheN(3 * (m + i + j - 1)), n);
      den = RING.multiply(den, RING.oneMinusXToTheN(3 * (2 * i + j - 1)), n);
    }
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(num, den), n);
  }

  private Polynomial<Z> outerProduct(final int n) {
    Polynomial<Z> num = RING.one();
    Polynomial<Z> den = RING.one();
    for (int i = 1; i <= n; ++i) {
      num = RING.multiply(RING.multiply(num, RING.oneMinusXToTheN(3 * i - 1), n), innerProduct(i, n, n), n);
      den = RING.multiply(den, RING.oneMinusXToTheN(3 * i - 2), n);
    }
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(num, den), n);
  }

  @Override
  public Z next() {
    return outerProduct(++mN).coeff(mN);
  }
}
