package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357791 a(n) = coefficient of x^n in A(x) such that: x = Sum_{n=-oo..+oo} x^n * (1 - x^n *  A(-x)^n)^n.
 * @author Gregory Morse
 */
public class A357791 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, term(n - k, 0, 1, (k & 1) == 0 ? -1 : 1, k, k, k));
    }
    return sum;
  }
}
