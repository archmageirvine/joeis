package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359916 a(n) = coefficient of x^n in A(x) such that A(x) = 1 + Sum_{n=-oo..+oo} x^(n*(3*n+1)/2) * (1/A(x)^(3*n) - A(x)^(3*n+1)).
 * @author Gregory Morse
 */
public class A359916 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A359916() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    // A = xB. The polar part (B^(-3) - B^(-2))/x has slope -1.
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      final int d = n - 1 - k * (3 * k + 1) / 2;
      sum = sum.add(power(d + 3 * k, -3 * k)).subtract(power(d - 3 * k - 1, 3 * k + 1));
    }
    return sum.subtract(power(n - 2, 1));
  }
}
