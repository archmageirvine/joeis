package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A354963 G.f. A(x) satisfies: 2 = Sum_{n=-oo..+oo} x^(2*n) * (A(x) - x^n)^n * (1 - x^n*A(x))^n.
 * @author Gregory Morse
 */
public class A354963 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n; k <= n; ++k) {
      if (k != 0) {
        final int step = Math.abs(k);
        final int d = n - (k < 0 ? 2 * k * (k + 1) : 2 * k);
        Z bin = Z.ONE;
        for (int i = 0; i * step <= d && !bin.isZero(); ++i) {
          sum = sum.add(term(d - i * step, k - i, 1, -1, step, 1, k).multiply(bin));
          bin = bin.multiply(i - k).divide(i + 1);
        }
      }
    }
    return sum;
  }
}
