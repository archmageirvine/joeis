package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A326327 A(n, k) = (m*k)! [x^k] MittagLefflerE(m, x)^(-n), for m = 2, n &gt;= 0, k &gt;= 0; square array read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A326327 extends UpperLeftTriangle {

  private final int mM;
  private final int mSign;

  A326327(final int m, final int sign) {
    super(0);
    mM = m;
    mSign = sign;
  }

  /** Construct the sequence. */
  public A326327() {
    this(2, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    // Differentiate F = E^(sign*n) and compare coefficients in E F' = sign*n E' F.
    Z sum = Z.ZERO;
    for (int j = 0; j < k; ++j) {
      sum = sum.add(getElement(n, j).multiply(Binomial.binomial(mM * k, mM * j)).multiply((long) mSign * n * (k - j) - j));
    }
    return sum.divide(k);
  }
}
