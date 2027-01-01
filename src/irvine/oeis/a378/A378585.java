package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A378585 G.f. A(x) satisfies Sum_{n=-oo..+oo} x^n * (1 - A(x)^n)^(n+2) = 0.
 * @author Gregory Morse
 */
public class A378585 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A378585() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 3; k <= n; ++k) {
      sum = sum.subtract(term(n - 2 - k, 0, 1, -1, k, k, k + 2));
    }
    return sum;
  }
}
