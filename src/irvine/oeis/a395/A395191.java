package irvine.oeis.a395;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A395191 Triangular array T(n, k) read by rows: Row n &gt; 0 gives the coefficient of x^(n-k) in the expansion of f_n(x) = Sum_{k=0..n} T(n, k)*x^(n-k), where T(n, n) and T(0, n) = 1 for any n. The n-th falling diagonal has the ordinary generating function: 1/f_n(x).
 * @author Sean A. Irvine
 */
public class A395191 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 0;
  private int mM = -1;

  private Polynomial<Z> t(final int n, final int maxK) {
    if (n == 0) {
      return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.one(), RING.oneMinusXToTheN(1)), maxK);
    }
    final Z[] c = new Z[Math.max(maxK, n + 1)];
    Arrays.fill(c, Z.ZERO);
    c[n] = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      c[n - j] = t(n - j, j).coeff(j);
    }
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.one(), Polynomial.create(c)), maxK);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mN - mM, mM).coeff(mM);
  }
}
