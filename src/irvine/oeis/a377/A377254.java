package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A377254 G.f. A(x) satisfies 1 = Sum_{n=-oo..+oo} ( x^(2*n-1) + (-A(x))^n )^n.
 * @author Gregory Morse
 */
public class A377254 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A377254() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      sum = sum.add(term(n + 1 - k * k, k * k, (k & 1) == 0 ? 1 : -1, 1, k - 1, -k, k));
    }
    return sum;
  }
}
