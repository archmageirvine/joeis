package irvine.oeis.a380;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A380899 Three-Catalan Triangle read by rows, for n&gt;=0 and k&gt;=0.
 * @author Gregory Morse
 */
public class A380899 extends LambdaTable {

  /** Construct the sequence. */
  public A380899() {
    super(0, 0, n -> new Integer[] {0, 3 * n}, (n, k) -> coefficient(2L * n, 3L * n + k).subtract(coefficient(2L * n, 3L * n + k + 1)));
  }

  private static Z coefficient(final long n, final long k) {
    // (1+x+x^2+x^3)^n = (1+x)^n (1+x^2)^n.
    Z sum = Z.ZERO;
    for (long j = Math.max(0, (k - n + 1) / 2); j <= Math.min(n, k / 2); ++j) {
      sum = sum.add(Binomial.binomial(n, j).multiply(Binomial.binomial(n, k - 2 * j)));
    }
    return sum;
  }
}
