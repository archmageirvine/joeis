package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A121775 T(n, k) = Sum_{d|n} phi(n/d)*binomial(d,k) for n&gt;0, T(0, 0) = 1. Triangle read by rows, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A121775 extends Triangle {

  /** Construct the sequence. */
  public A121775() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int d = Math.max(1, k); d <= n; ++d) {
      if (n % d == 0) {
        sum = sum.add(Functions.BINOMIAL.z(d, k).multiply(Functions.PHI.z(n / d)));
      }
    }
    return sum;
  }
}
