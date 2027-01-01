package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A293385 G.f. A(x) satisfies: A(x) = Sum_{-oo..+oo} (x - A(x)^n)^(n+1).
 * @author Gregory Morse
 */
public class A293385 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A293385() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 2; k <= n; ++k) {
      sum = sum.add(term(n - k, 0, 1, -1, k - 1, k, k + 1));
    }
    return sum;
  }
}
