package irvine.oeis.a033;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A033763 Product t2(q^d); d | 4, where t2 = theta2(q)/(2*q^(1/4)).
 * @author Sean A. Irvine
 */
public class A033763 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;
  private int mLimit = -1;
  private Polynomial<Z> mCounts;

  protected int base() {
    return 4;
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = 2 * mN;
      mCounts = RING.one();
      // After removing the leading monomial, theta2 in x^2 is the triangular-number series.
      final Polynomial<Z> psi = RING.empty();
      for (int j = 0; (long) j * (j + 1) / 2 <= mLimit; ++j) {
        while (psi.size() < j * (j + 1) / 2) {
          psi.add(Z.ZERO);
        }
        psi.add(Z.ONE);
      }
      for (int k = 1; k <= base(); ++k) {
        if (base() % k == 0) {
          mCounts = RING.multiply(mCounts, psi.substitutePower(k, mLimit), mLimit);
        }
      }
    }
    return mCounts.coeff(mN);
  }
}
