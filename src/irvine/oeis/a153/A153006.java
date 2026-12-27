package irvine.oeis.a153;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A153006 Toothpick sequence starting at the outside corner of an infinite square from which protrudes a half toothpick.
 * @author Sean A. Irvine
 */
public class A153006 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;
  private int mLim = 1;
  private Polynomial<Z> mInnerProduct = Polynomial.create(0, 1, 2, 3, 2);
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    if (++mN > mLim) {
      mLim *= 2;
      // Multiply by 1 + x^(2*mLim-1) + 2*x^(2*mLim).
      mInnerProduct = RING.add(mInnerProduct, mInnerProduct.shift(2 * mLim - 1), RING.multiply(mInnerProduct, Z.TWO).shift(2 * mLim));
    }
    mSum = mSum.add(mInnerProduct.coeff(mN));
    return mSum;
  }
}
