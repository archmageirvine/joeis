package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A378583 G.f. A(x) satisfies 1 + 3*A(x) = Sum_{n=-oo..+oo} (x + A(x)^n)^n.
 * @author Gregory Morse
 */
public class A378583 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A378583() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    // Substitute A(x) = x B(x), where B(0) = 1.
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      sum = sum.add(term(n + 1 - k, 0, 1, 1, k - 1, k, k));
    }
    return sum;
  }
}
