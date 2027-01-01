package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A215129 G.f.: Sum_{n&gt;=0} d^n/dx^n (2*x + x^2)^(2*n) / n!.
 * @author Gregory Morse
 */
public class A215129 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    Z sum = Z.ZERO;
    for (int k = (n + 2) / 3; k <= n; ++k) {
      sum = sum.add(Functions.BINOMIAL.z((long) n + k, k).multiply(Functions.BINOMIAL.z(2L * k, n - k)).shiftLeft(3L * k - n));
    }
    return sum;
  }
}
