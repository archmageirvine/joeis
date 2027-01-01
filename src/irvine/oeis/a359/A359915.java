package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359915 a(n) = coefficient of x^n in A(x) such that A(x) = Sum_{n=-oo..+oo} (x*A(x))^(n*(3*n+1)/2) * (1/x^(3*n) - x^(3*n+1)).
 * @author Gregory Morse
 */
public class A359915 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    // Combine the polar terms as A(A-1)/x.
    Z sum = power(n - 1, 1).subtract(power(n, 2));
    for (int k = -n - 1; k <= n + 1; ++k) {
      final int p = k * (3 * k + 1) / 2;
      if (k != 1) {
        sum = sum.subtract(power(n - 1 - p + 3 * k, p));
      }
      if (k != -1) {
        sum = sum.add(power(n - 2 - p - 3 * k, p));
      }
    }
    return sum;
  }
}
