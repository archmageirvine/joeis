package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A355151 G.f. A(x) satisfies: (1 - x)/(1 + x) = Sum_{n=-oo..+oo} (-1)^n * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A355151 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A355151() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    // The unit series is A(x)/x.
    Z sum = (n & 1) == 0 ? Z.ONE : Z.NEG_ONE;
    for (int k = 2; k * k <= n + 1; ++k) {
      sum = sum.signedAdd((k & 1) == 0, power(n + 1 - k * k, k * k));
    }
    return sum;
  }
}
