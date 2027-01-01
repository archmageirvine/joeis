package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359914 a(n) = coefficient of x^n in A(x) such that 2 = Sum_{n=-oo..+oo} (-1)^n * x^(n*(3*n-1)/2) * A(x)^(3*n) * (1 + x^n*A(x)).
 * @author Gregory Morse
 */
public class A359914 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, power(n - k * (3 * k - 1) / 2, 3 * k).add(power(n - k * (3 * k + 1) / 2, 3 * k + 1)));
    }
    return sum;
  }
}
