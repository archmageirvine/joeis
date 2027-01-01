package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A363139 Expansion of A(x) satisfying -x = Sum_{n=-oo..+oo} (-x)^n * (1 - (-x)^n)^n / A(x)^n.
 * @author Gregory Morse
 */
public class A363139 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, term(n - k, -k, 1, (k & 1) == 0 ? -1 : 1, k, 0, k));
    }
    return sum;
  }
}
