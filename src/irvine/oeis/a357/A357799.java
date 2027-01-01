package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357799 a(n) = coefficient of x^n in A(x) such that: 1 = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * (A(x) + x^n)^(n+1).
 * @author Gregory Morse
 */
public class A357799 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, term(n - k * (k + 1) / 2, k + 1, 1, 1, k, -1, k + 1));
    }
    return sum;
  }
}
