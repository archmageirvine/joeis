package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A360580 Expansion of g.f. A(x) satisfying x = P(x) * Sum_{n=-oo..+oo} x^(n*(3*n+1)/2) * (A(x)^(3*n) - 1/A(x)^(3*n+1)), where P(x) = 1/Product_{n&gt;=1} (1 - x^n).
 * @author Gregory Morse
 */
public class A360580 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    // Multiply by the Euler product and use the pentagonal number theorem.
    Z sum = Z.ZERO;
    for (int k = -n; k <= n; ++k) {
      final int d = n - k * (3 * k + 1) / 2;
      if (d >= 0) {
        if (d == 1) {
          sum = sum.add((k & 1) == 0 ? 1 : -1);
        }
        sum = sum.subtract(power(d, 3 * k)).add(power(d, -3 * k - 1));
      }
    }
    return sum;
  }
}
