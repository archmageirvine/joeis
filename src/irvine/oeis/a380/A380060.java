package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A380060 G.f. A(x) satisfies A(x) = Sum_{n=-oo..+oo} x^(n^2) * (A(x) - x^n)^n/(1 - x^n*A(x))^n.
 * @author Gregory Morse
 */
public class A380060 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    // The summands at k and -k coincide.
    Z sum = Z.ZERO;
    for (int k = 1; k * k <= n; ++k) {
      Z bin = Z.ONE;
      for (int i = 0; i <= k; ++i) {
        sum = sum.add(term(n - k * (k + i), k - i, 1, -1, k, 1, -k).multiply(bin));
        bin = bin.multiply(i - k).divide(i + 1);
      }
    }
    return sum.multiply2();
  }
}
