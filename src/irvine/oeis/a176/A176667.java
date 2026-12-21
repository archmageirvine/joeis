package irvine.oeis.a176;

import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A176667 A triangle of polynomial coefficients:p(x,n)=Sum[(k + 1)^n*Binomial[x, k], {k, 0, Infinity}]/2^(x - n).
 * @author Gregory Morse
 */
public class A176667 extends Triangle {

  private final IntUnaryOperator mShift;
  private final int mSign;
  private Z[] mCoeffs;

  A176667(final IntUnaryOperator shift, final int sign) {
    mShift = shift;
    mSign = sign;
  }

  /** Construct the sequence. */
  public A176667() {
    this(n -> 2, 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      // Expand (shift + 2*sign*j)^n in falling factorials of j.
      // Under binomial averaging the i-th falling factorial becomes (x)_i / 2^i.
      mCoeffs = new Z[n + 1];
      mCoeffs[0] = Z.ONE;
      final int shift = mShift.applyAsInt(n);
      for (int m = 1; m <= n; ++m) {
        mCoeffs[m] = Z.ZERO;
        for (int i = m; i > 0; --i) {
          mCoeffs[i] = mCoeffs[i].multiply(shift + 2L * mSign * i).signedAdd(mSign > 0, mCoeffs[i - 1]);
        }
        mCoeffs[0] = mCoeffs[0].multiply(shift);
      }
    }
    Z sum = Z.ZERO;
    for (int i = k; i <= n; ++i) {
      sum = sum.add(mCoeffs[i].multiply(Functions.STIRLING1.z(i, k)));
    }
    return sum;
  }
}
