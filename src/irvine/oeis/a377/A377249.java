package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A377249 G.f. A(x) satisfies 1 - x = Sum_{n=-oo..+oo} (x^(2*n) - A(x))^n.
 * @author Gregory Morse
 */
public class A377249 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A377249() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      sum = sum.add(term(n + 1 - k, k, -1, 1, 2 * k - 1, -1, k));
    }
    return sum;
  }
}
