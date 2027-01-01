package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A379198 G.f. A(x) satisfies 2 = Sum_{n=-oo..+oo} x^n * (1 + x^n)^n * (1+x)^(n^2) * A(x)^n.
 * @author Gregory Morse
 */
public class A379198 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      final int shift = k < 0 ? k * (k + 1) : k;
      Z bin = Z.ONE;
      for (int i = 0; i <= n - shift && i <= k * k; ++i) {
        sum = sum.add(term(n - k - i, k, 1, 1, k, 0, k).multiply(bin));
        bin = bin.multiply(k * k - i).divide(i + 1);
      }
    }
    return sum;
  }
}
