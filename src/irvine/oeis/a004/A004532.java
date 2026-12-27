package irvine.oeis.a004;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A004532 Theta series of {D_10}^{+} lattice.
 * @author Sean A. Irvine
 */
public class A004532 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mEven;
  private Polynomial<Z> mOdd;
  private int mN = -1;
  private int mLimit = -1;

  private Polynomial<Z> power(final Polynomial<Z> theta) {
    // Multiplication by the sparse theta polynomial keeps the intermediate products short.
    Polynomial<Z> prod = RING.one();
    for (int k = 0; k < 10; ++k) {
      prod = RING.multiply(theta, prod, mLimit);
    }
    return prod;
  }

  @Override
  public Z next() {
    ++mN;
    final int n = mN / 2;
    if (n > mLimit) {
      mLimit = 2 * n;
      // theta3 and theta4 agree at even indices after taking powers.
      mEven = power(ThetaFunctions.theta3z(mLimit));
      mOdd = power(ThetaFunctions.theta2(mLimit).shift(new Q(-1, 4)).toPolynomial());
    }
    return (mN & 1) == 0 ? ((n & 1) == 0 ? mEven.coeff(n) : Z.ZERO) : (n < 2 ? Z.ZERO : mOdd.coeff(n - 2).divide2());
  }
}
