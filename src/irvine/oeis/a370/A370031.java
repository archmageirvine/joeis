package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A370031 G.f. A(x) satisfies Sum_{n=-oo..+oo} (x^n - A(x))^n = Sum_{n&gt;=0} x^(n^2).
 * @author Gregory Morse
 */
public class A370031 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A370031() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    final int root = (int) Math.sqrt(n + 1L);
    Z sum = root * root == n + 1 ? Z.NEG_ONE : Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      sum = sum.add(term(n + 1 - k, k, -1, 1, k - 1, -1, k));
    }
    return sum;
  }
}
