package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A360584 Expansion of A(x) satisfying [x^n] A(x) / (1 + x*A(x)^(n+2)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A360584 extends ImplicitPowerSeries {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Z term = power(n - k, 1L + (n + 2L) * k);
      sum = (k & 1) == 1 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }
}
