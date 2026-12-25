package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A385437 Triangle read by rows: T(n,k) is the number of proper vertex colorings of the n-complete bipartite graph with a perfect matching removed using exactly k interchangeable colors, for n &gt;= 1 and 2 &lt;= k &lt;= 2n.
 * @author Gregory Morse
 */
public class A385437 extends BaseTriangle {
  /** Construct the sequence. */
  public A385437() {
    super(1, 1, 2, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int s = Math.max(0, n - k); s <= n; ++s) {
      final int c = k - n + s;
      Z total = Z.ZERO;
      for (int j = 0; j <= c; ++j) {
        total = total.add(Functions.STIRLING2.z(s, j).multiply(Functions.STIRLING2.z(s, c - j)));
      }
      sum = sum.add(Binomial.binomial(n, s).multiply(total));
    }
    return sum;
  }
}
