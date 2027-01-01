package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359669 a(n) = coefficient of x^n in A(x) where x = Sum_{n=-oo..+oo} (-1)^(n-1) * x^(n*(n+1)) * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A359669 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, power(n - k * (k + 1), k * k));
    }
    return sum;
  }
}
