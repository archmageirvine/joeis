package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002681 Numerators of coefficients for repeated integration.
 * @author Sean A. Irvine
 */
public class A002681 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mProduct = RING.one();

  private int mN = 0;
  protected Q mA = computeM(0);

  protected Q computeM(final int n) {
    // With u = x^2 the factor 2x dx becomes du.
    if (mProduct.degree() > n) {
      mProduct = RING.one();
    }
    while (mProduct.degree() < n) {
      final long k = mProduct.degree() + 1;
      mProduct = RING.multiply(mProduct, Polynomial.create(-k * k, 1));
    }
    Q sum = Q.ZERO;
    for (int j = 0; j <= n; ++j) {
      sum = sum.add(new Q(mProduct.coeff(j), j + 1));
    }
    return sum.divide(Functions.FACTORIAL.z(2 * n + 1));
  }

  protected Q a(final int n) {
    final Q m = computeM(n);
    final Q r = m.multiply(2L * n).add(mA.multiply(n).divide(2));
    mA = m;
    return r;
  }

  @Override
  public Z next() {
    return a(++mN).num();
  }
}
