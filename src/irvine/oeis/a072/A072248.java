package irvine.oeis.a072;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A072248 Triangle T(n,k) (n &gt;= 2, 1 &lt;= k &lt;= n-1) giving number of non-crossing trees with n nodes and height k.
 * @author Sean A. Irvine
 */
public class A072248 extends Sequence2 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 1;
  private int mM = 0;

  private Polynomial<Z> t(final int k, final int n) {
    if (k == 0) {
      return RING.x();
    }
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.x(), RING.subtract(RING.one(), RING.pow(t(k - 1, n), 2, n).shift(-1))), n);
  }

  @Override
  public Z next() {
    if (++mM >= mN) {
      ++mN;
      mM = 1;
    }
    return t(mM, mN).coeff(mN).subtract(t(mM - 1, mN).coeff(mN));
  }
}
